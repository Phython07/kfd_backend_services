package za.co.cyber.systems.food.ordering.foodorderingservice.repo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.Update;
import org.springframework.stereotype.Repository;
import za.co.cyber.systems.food.ordering.foodorderingservice.exceptions.ShopNotFoundException;
import za.co.cyber.systems.food.ordering.foodorderingservice.model.*;

import java.util.List;
import java.util.Optional;

import static java.util.Optional.ofNullable;
import static org.springframework.data.mongodb.core.query.Criteria.where;
import static org.springframework.data.mongodb.core.query.Query.query;
import static org.springframework.data.mongodb.core.query.Update.update;

@Repository
public class FoodOrderingServiceRepository implements IFoodOrderingServiceRepository{

    private final MongoTemplate mongoTemplate;
    private static final String MENU_ITEM_COLLECTION = "menuitem";
    private static final String MENU_CATEGORY_COLLECTION = "menucategory";
    private static final String SHOP_COLLECTION = "shop";
    private static final String STORE_OWNER_COLLECTION = "storeowner";
    private static final String SUB_MENU_COLLECTION = "submenu";
    private static final String ORDER_COLLECTION = "order";
    private static final String PLACE_ORDER_COLLECTION = "placeorder";
    private static final String ORDER_MANAGER_COLLECTION = "ordermanager";


    //private final Clock clock;

    @Autowired
    public FoodOrderingServiceRepository(MongoTemplate mongoTemplate) {
        this.mongoTemplate = mongoTemplate;
        //this.clock = clock;
    }


    @Override
    public MenuItem saveMenu(MenuItem menuItem) {
       return mongoTemplate.save(menuItem,MENU_ITEM_COLLECTION);
    }

    @Override
    public MenuCategory saveMenuCategory(MenuCategory menuCategory) {
       return mongoTemplate.save(menuCategory,MENU_CATEGORY_COLLECTION);
    }



    @Override
    public Shop saveShop(Shop shop) {
        return mongoTemplate.save(shop, SHOP_COLLECTION);
    }

    @Override
    public StoreOwner saveStoreOwner(StoreOwner storeOwner) {
        return mongoTemplate.save(storeOwner, STORE_OWNER_COLLECTION);
    }

    @Override
    public List<Order> findAllOrders() {
        return mongoTemplate.findAll(Order.class, ORDER_COLLECTION);
    }

    @Override
    public Shop findVerificationCodeByShopName(String verificationCode) {
        return mongoTemplate.findOne(query(where("verificationCode").is(verificationCode)), Shop.class, SHOP_COLLECTION);
    }

    @Override
    public List<PlaceOrder> findAllOrdersByStatus(String status) {
        return mongoTemplate.find(query(where("orderStatus").is(status)),PlaceOrder.class, PLACE_ORDER_COLLECTION);
    }

    @Override
    public PlaceOrder placeOrder(PlaceOrder placeOrder) {
        return mongoTemplate.save(placeOrder, PLACE_ORDER_COLLECTION);
    }

    @Override
    public List<PlaceOrder> findAllPlacedOrdersByShopId(String shopId) {

        return mongoTemplate.find(query(where("shopId").is(shopId)),PlaceOrder.class, PLACE_ORDER_COLLECTION);

    }

    @Override
    public List<PlaceOrder> findAllPlacedOrdersByShopIdAndStatus(String shopId, String status) {
       Criteria criteria1 =  where("shopId").is(shopId).and("orderStatus").is(status);
         return mongoTemplate.find(query(criteria1),PlaceOrder.class, PLACE_ORDER_COLLECTION);
    }

    @Override
    public MenuItem findMenuItemNameById(String menuItemId) {
        return mongoTemplate.findOne(query(where("id").is(menuItemId)),MenuItem.class, MENU_ITEM_COLLECTION);
    }

    @Override
    public List<PlaceOrder> findOrdersByOrderNumber(String orderNumber) {
        return mongoTemplate.find(query(where("orderNumber").is(orderNumber)),PlaceOrder.class, PLACE_ORDER_COLLECTION);
    }
    @Override
    public long findOrderCountByShopId(String shopId,String orderStatus) {
        return mongoTemplate.count(query(where("shopId").is(shopId).and("orderStatus").is("NEW")), PlaceOrder.class, PLACE_ORDER_COLLECTION);
    }

    @Override
    public OrderManager saveOrderManager(OrderManager orderManager) {
        return mongoTemplate.save(orderManager, ORDER_MANAGER_COLLECTION);
    }

    @Override
    public OrderManager updateOrderManager(OrderManager orderManager, String shopId, String currentDate) {

        Update currentCounterUpdate = update("currentCounter", orderManager.getCurrentCounter()).set("currentBalance", orderManager.getCurrentBalance());

        return mongoTemplate.findAndModify(query(where("shopId").is(shopId).and("currentDate").is(currentDate)), currentCounterUpdate,OrderManager.class,ORDER_MANAGER_COLLECTION);

    }

    @Override
    public OrderManager updateOrderManager(OrderManager orderManager) {
        return null;
    }

    @Override
    public OrderManager findByShopIdAndDate(String shopId, String date) {
        Query  findByShopIdAndDateQuery = query(where("shopId").is(shopId).and("currentDate").is(date));
        return mongoTemplate.findOne(findByShopIdAndDateQuery,OrderManager.class,ORDER_MANAGER_COLLECTION);
    }

    @Override
    public PlaceOrder findOrdersByOrderNumberAndStatus(String orderNumber, String status) {
 //       List<PlaceOrder> p = mongoTemplate.find(query(where("orderNumber").is(orderNumber)),PlaceOrder.class,PLACE_ORDER_COLLECTION);
        return mongoTemplate.findAndModify(query(where("orderNumber").is(orderNumber)),update("orderStatus",OrderStatus.valueOf(status)),PlaceOrder.class,PLACE_ORDER_COLLECTION);
    }





    @Override
    public List<MenuItem> findMenuItemByShopId(String shopId, String categoryId) {
          return mongoTemplate.find(query(where("shopId").is(shopId).and("categoryId").is(categoryId)), MenuItem.class, MENU_ITEM_COLLECTION);
    }

    @Override
    public List<MenuItem> findMenuItemByCategoryId(String categoryId) {
        return mongoTemplate.find(query(where("categoryId").is(categoryId)), MenuItem.class, MENU_ITEM_COLLECTION);

    }


    @Override
    public Optional<Shop> findShopById(String shopId) throws ShopNotFoundException {
        return ofNullable(mongoTemplate.findOne(query(where("id").is(shopId)), Shop.class, SHOP_COLLECTION));

    }

    @Override
    public Shop findShopByUsername(String username) {
        return  mongoTemplate.findOne(query(where("ownerEmail").is(username)), Shop.class, SHOP_COLLECTION);
    }


    @Override
    public Order saveOrder(Order order) {
       return mongoTemplate.save(order,ORDER_COLLECTION);
    }


    @Override
    public Optional<MenuItem> findMenuByName(String menuName) {
        return ofNullable(mongoTemplate.findOne(query(where("name").is(menuName)), MenuItem.class, MENU_ITEM_COLLECTION));
    }


    @Override
    public Optional<MenuCategory> findMenuCategoryByName(String menuName) {
        return ofNullable(mongoTemplate.findOne(query(where("name").is(menuName)), MenuCategory.class, MENU_CATEGORY_COLLECTION));
    }

    @Override
    public Optional<MenuItem> findMenuItemById(String id) {
        return ofNullable(mongoTemplate.findOne(query(where("id").is(id)), MenuItem.class, MENU_ITEM_COLLECTION));
    }

    @Override
    public Optional<Shop> findShopByName(String shopName) {
        return ofNullable(mongoTemplate.findOne(query(where("shopName").is(shopName)), Shop.class, SHOP_COLLECTION));
    }

    @Override
    public Optional<MenuItem> findMenuById(String menuId) {
        return ofNullable(mongoTemplate.findOne(query(where("id").is(menuId)), MenuItem.class, MENU_ITEM_COLLECTION));
    }


    @Override
    public List<MenuItem> findAllMenu() {
        return mongoTemplate.findAll(MenuItem.class, MENU_ITEM_COLLECTION);
    }

    @Override
    public List<MenuCategory> findAllMenuCategory() {
        return mongoTemplate.findAll(MenuCategory.class, MENU_CATEGORY_COLLECTION);
    }
    @Override
    public MenuCategory findMenuCategoryById(String id) {
        return mongoTemplate.findOne(query(where("id").is(id)),MenuCategory.class, MENU_CATEGORY_COLLECTION);
    }
    @Override
    public List<Shop> findAllShop() {
        return mongoTemplate.findAll(Shop.class, SHOP_COLLECTION);
    }


    @Override
    public MenuItem updateMenu(MenuItem updatedMenuItem, String menuId) {
        MenuItem menuItem = mongoTemplate.findOne(query(where("id").is(menuId)), MenuItem.class, MENU_ITEM_COLLECTION);
        menuItem.setIsActive(updatedMenuItem.getIsActive());
        menuItem.setDescription(updatedMenuItem.getDescription());
        menuItem.setName(updatedMenuItem.getName());
        menuItem.setShopName(updatedMenuItem.getShopName());
        menuItem.setPrice(updatedMenuItem.getPrice());
        menuItem.setCategoryId(updatedMenuItem.getCategoryId());
        menuItem.setShopId(updatedMenuItem.getShopId());
        return mongoTemplate.save(menuItem, MENU_ITEM_COLLECTION);
    }

   // @Override
    public Shop updateShop(Shop updatedShop,String shopId) {
        Shop shop = mongoTemplate.findOne(query(where("id").is(shopId)), Shop.class, SHOP_COLLECTION);

        return mongoTemplate.save(shop, SHOP_COLLECTION);
    }

 /*   @Override
    public SubMenu updateSubMenu(SubMenu updateSubMenu,String id){
        SubMenu subMenu = mongoTemplate.findOne(query(where("id").is(id)), SubMenu.class, SUB_MENU_COLLECTION);

        subMenu.setId(subMenu.getId());
        subMenu.setActive(updateSubMenu.isActive());
        subMenu.setDescription(updateSubMenu.getDescription());
        subMenu.setName(updateSubMenu.getName());
        subMenu.setPrice(updateSubMenu.getPrice());

        return mongoTemplate.save(subMenu, SUB_MENU_COLLECTION);
    }*/



}

