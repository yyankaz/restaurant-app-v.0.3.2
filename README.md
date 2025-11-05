# Restaurant application
___
**Yana Zavalniuk**  
Java developer • Started: September 2025
___
Pet-project that simulating a restaurant system with all main functions,
including customer management, staff authorization, and menu operations.
___
## User journey
### Full user journey scheme below:
![Customer Flow](./img/user-journey-uml-scheme.png)
___
### Roles and access
- *ADMIN* can:
    - View the full list of customers.
    - Manually add new customers.
    - Edit existing customer data.
    - Delete customers from the database.
    - View and manage the full menu.
    - Add new dishes.
    - Update existing ones (name, price, category, etc.).
    - Remove dishes that are no longer available.
- *CUSTOMER* can:
    - Be registered(CLIENT) or not registered(GUEST).
    - Non-registered customers will be offered to register.
        - If they accept – registration form is shown.
        - If they decline – they continue browsing as guest.
    - Registered customers have:
        - Access to personalized bonuses.
        - Discounted prices (optional).
        - Additional features that will be explained in further user behavior sections.

### Menu and ordering flow
- All customers — both registered and not — can access the menu and browse available dishes.
- The menu is divided into categories: meat, seafood, vegan, drinks, desserts.
- There's also a Children's Menu, which works like a constructor. Users can choose options
  for each position: main dish, side dish, drink, dessert, toy. It's possible to skip positions if preferred.
- Each dish (from any menu section) can be:
    - Opened for details (description, ingredients, etc.).
    - Added to the shopping basket.
    - Chosen in any quantity or left unselected.
- After selecting dishes, users proceed to the shopping basket:
    - The basket displays all selected items and their prices.
    - Registered users may see different prices due to discounts,
      bonus systems, or special offers.
- Customers can:
    - Edit quantities
    - Remove any dish
    - Return to the menu to add more
- When satisfied with the selection, the customer proceeds to payment.
- After payment, customers receive their order.
___
## Project architecture 
### Entities relation scheme
![Entities relation scheme](./img/Entities_relation_scheme.png)

### Role-based access control (RBAC) matrix
![Role-based_matrix](./img/Role-based_access_control_matrix.drawio.png)

### API endpoints
(in progress...) -- Swagger/OpenAPI




