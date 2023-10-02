package za.co.cyber.systems.food.ordering.foodorderingservice.service;

import org.bson.BsonBinarySubType;
import org.bson.types.Binary;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import za.co.cyber.systems.food.ordering.foodorderingservice.dto.ClientMenuView;
import za.co.cyber.systems.food.ordering.foodorderingservice.dto.StoreOwnerLoginResponseDto;
import za.co.cyber.systems.food.ordering.foodorderingservice.exceptions.FailedToPlaceOrderException;
import za.co.cyber.systems.food.ordering.foodorderingservice.exceptions.ShopNotFoundException;
import za.co.cyber.systems.food.ordering.foodorderingservice.login.FoodEncrypter;
import za.co.cyber.systems.food.ordering.foodorderingservice.model.*;
import za.co.cyber.systems.food.ordering.foodorderingservice.repo.FoodOrderingServiceRepository;
import za.co.cyber.systems.food.ordering.foodorderingservice.repo.IFoodOrderingService;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.*;


@Service
public class FoodOrderingService implements IFoodOrderingService {

    private static int ORDER_COUNTER =0;
    private final FoodOrderingServiceRepository foodOrderingServiceRepository;

    @Autowired
    public FoodOrderingService(FoodOrderingServiceRepository foodOrderingServiceRepository) {
        this.foodOrderingServiceRepository = foodOrderingServiceRepository;
    }
    @Override
    public MenuItem updateMenu(MenuItem menuItem, String menuId, InputStream incomingImageData) {
        if(menuItem != null){
            menuItem.setImage(new Binary(BsonBinarySubType.BINARY, getImage(incomingImageData)));
            return foodOrderingServiceRepository.updateMenu(menuItem,menuId);
        }
        return null;
    }

    public Shop updateShop(Shop shop, String shopId, InputStream incomingImageData) {
        if(shop != null){
            //shop.setImage(new Binary(BsonBinarySubType.BINARY, getImage(incomingImageData)));

            return null;//foodOrderingServiceRepository.updateShop(shop,shopId);
        }
        return null;
    }


    @Override
    public MenuItem saveMenu(MenuItem menuItem, InputStream inputStream)  {
       MenuItem existingMenuItem = foodOrderingServiceRepository.findMenuByName(menuItem.getName()).orElse(null);
       if(existingMenuItem == null) {
               menuItem.setImage(new Binary(BsonBinarySubType.BINARY, getImage(inputStream)));
               return foodOrderingServiceRepository.saveMenu(menuItem);
       }
       return null;
    }

    @Override
    public MenuCategory saveMenuCategory(List<MenuCategory> menuCategoryList, InputStream inputStream)  {
        for(MenuCategory menuCategory : menuCategoryList) {
            MenuCategory existingMenu = foodOrderingServiceRepository.findMenuCategoryByName(menuCategory.getName()).orElse(null);
            if (existingMenu == null) {
                menuCategory.setImage(new Binary(BsonBinarySubType.BINARY, getImage(inputStream)));
                foodOrderingServiceRepository.saveMenuCategory(menuCategory);
            }
        }
        return null;
    }

    @Override
    public MenuCategory findMenuCategoryById(String id) {
        return foodOrderingServiceRepository.findMenuCategoryById(id);
    }

    @Override
    public Shop saveShop(Shop shop, InputStream inputStream)  {
        Shop existingShop = foodOrderingServiceRepository.findShopByName(shop.getShopName()).orElse(null);
        if(existingShop == null) {
            String encryptedStoreKey = FoodEncrypter.getInstance().encryptPasswordCode(shop.getPassCode());
            shop.setShopLogo(new Binary(BsonBinarySubType.BINARY, getImage(inputStream)));
            shop.setActive(false);
            shop.setVerificationCode(generateVerificationCode("#"+shop.getShopName() + shop.getShopRegNo()));
            StoreOwner storeOwner = StoreOwner.builder().encodedStoreKey(encryptedStoreKey).email(shop.getOwnerEmail()).build();
            storeOwner.setEmail(shop.getOwnerEmail());
            saveStoreOwner(storeOwner);
            shop.setStoreOwner(storeOwner);

            return foodOrderingServiceRepository.saveShop(shop);
        }
        return null;
    }


    void findCategoryMenu(){

    }

    @Override
    public Shop findVerificationCodeByShopName(String verificationCode) {
        return foodOrderingServiceRepository.findVerificationCodeByShopName(verificationCode);
    }

    private String generateVerificationCode(String code) {

        return UUID.randomUUID().toString();
    }


    @Override
    public Optional<MenuItem> findMenuByName(String menuName) {
        return foodOrderingServiceRepository.findMenuByName(menuName);
    }

    @Override
    public List<MenuItem> findAllMenu() {
        return foodOrderingServiceRepository.findAllMenu();
    }

    @Override
    public List<MenuCategory> findAllMenuCategory() {
        return foodOrderingServiceRepository.findAllMenuCategory();
    }



    @Override
    public List<Shop> findAllShop() {
        return foodOrderingServiceRepository.findAllShop();
    }



    @Override
    public Order saveOrder(Order order) {
        return foodOrderingServiceRepository.saveOrder(order);
    }

    @Override
    public PlaceOrder placeOrder(PlaceOrder placeOrder) throws FailedToPlaceOrderException {
        String orderNumber = "" + ORDER_COUNTER++;
        placeOrder.setOrderNumber(orderNumber);
        placeOrder.setOrderStatus(OrderStatus.NEW);
        placeOrder.setDate(new Date());

        try {
            foodOrderingServiceRepository.findShopById(placeOrder.getShopId()).orElseThrow();
            boolean isNoCategoryFound = foodOrderingServiceRepository.findMenuItemByCategoryId(placeOrder.getCategoryId()).isEmpty();
            //description
            if(isNoCategoryFound){
                throw new FailedToPlaceOrderException("Failed to place order please try again later!");
            }
        } catch (ShopNotFoundException e) {
            throw new FailedToPlaceOrderException(e.getMessage());
        }

        return foodOrderingServiceRepository.placeOrder(placeOrder);

    }

    @Override
    public PlaceOrder findOrdersByOrderNumberAndStatus(String orderNumber, String status) {
        return foodOrderingServiceRepository.findOrdersByOrderNumberAndStatus(orderNumber,status);
    }

    @Override
    public Shop findShopByName(String name) {
        Optional<Shop> listOfShops = foodOrderingServiceRepository.findShopByName(name);

        return listOfShops.get();
    }
    @Override
    public void verifyStore(Shop verifyShop){
        verifyShop.setActive(true);
        verifyShop.setVerificationCode(null);//Note:this will remove the field in mongodb
        foodOrderingServiceRepository.saveShop(verifyShop);
    }

    private void saveStoreOwner(StoreOwner storeOwner){
        foodOrderingServiceRepository.saveStoreOwner(storeOwner);
    }


    @Override
    public List<Order> findAllOrders() {
        return foodOrderingServiceRepository.findAllOrders();
    }




    @Override
    public List<PlaceOrder> findOrdersByOrderNumber(String orderNumber) {
        return foodOrderingServiceRepository.findOrdersByOrderNumber(orderNumber);
    }

    @Override
    public List<PlaceOrder> findAllOrdersByStatus(String status) {
        return foodOrderingServiceRepository.findAllOrdersByStatus(status);
    }

    @Override
    public List<MenuItem> findMenuItemByShopId(String shopId,String categoryId) {
        return foodOrderingServiceRepository.findMenuItemByShopId(shopId, categoryId);
    }

    @Override
    public List<MenuItem> findMenuItemByCategoryId(String categoryId) {
        return foodOrderingServiceRepository.findMenuItemByCategoryId(categoryId);
    }

    @Override
    public MenuItem findMenuItemById(String menuItemId) {
        return foodOrderingServiceRepository.findMenuItemNameById(menuItemId);
    }

    @Override
    public long findOrderCountByShopId(String shopId,String orderStatus) {
        return foodOrderingServiceRepository.findOrderCountByShopId(shopId,orderStatus);
    }

    @Override
    public Optional<Shop> findShopById(String shopId) throws ShopNotFoundException {
        return foodOrderingServiceRepository.findShopById(shopId);
    }

    @Override
    public List<PlaceOrder> findAllPlacedOrdersByShopId(String shopId ) {
        return foodOrderingServiceRepository.findAllPlacedOrdersByShopId(shopId );
    }

    @Override
    public List<PlaceOrder> findAllPlacedOrdersByShopIdAndStatus(String shopId, String status) {
        return foodOrderingServiceRepository.findAllPlacedOrdersByShopIdAndStatus(shopId,status);
    }

    @Override
    public StoreOwnerLoginResponseDto findShopByUsername(String username) {
        StoreOwnerLoginResponseDto response = new StoreOwnerLoginResponseDto();

        Shop shop = foodOrderingServiceRepository.findShopByUsername(username);

        if(shop != null){
            if(shop.isActive()){
                response.setAuthenticated(true);
                response.setShopSession(shop.getId());//TODO shopId as sessionId
                response.setShopName(shop.getShopName());
                response.setMessage("You are are loggedIn to your store "+username+" !");
            }else {
                response.setShopName(shop.getShopName());
                response.setMessage(shop.getShopName()+" is not activated please find email sent and activate first!");
            }
        }else{
            response.setMessage("Uhh i hope you are not in the wrong store "+username+" !");
        }
        return response;
    }

    public List<ClientMenuView> getClientViewMenu(){
        List<ClientMenuView> listOfClientMenuView = new ArrayList<>();
        List<MenuItem> listOfMenuItems = findAllMenu();
         ClientMenuView clientMenuView = null;

        for(MenuItem menuItem : listOfMenuItems){
            clientMenuView = new ClientMenuView(menuItem.getId(), menuItem.getName(), menuItem.getDescription(), menuItem.getIsActive(),new ArrayList<>());

            listOfClientMenuView.add(clientMenuView);
        }

        System.out.println("listOfClientMenuView "+listOfClientMenuView.size());
        return listOfClientMenuView;
    }

    private byte[] getImage(InputStream inputStream){
        if(inputStream != null) {
            StringBuilder sb = new StringBuilder();

            BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream));

            String line = null;
            try {
                while ((line = reader.readLine()) != null) {
                    sb.append(line);
                }
                String data = sb.toString();
                return Base64.getDecoder().decode(data);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        return new byte[]{};

    }


    void SendMail(){

    }
}
