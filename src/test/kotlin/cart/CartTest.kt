package cart

import BaseUiTest
import data.TestData
import io.qameta.allure.Epic
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Test
import pages.LoginPage

@Epic("Cart page")
class CartTest: BaseUiTest() {

    @Test
    @DisplayName("Back from cart page to product page")
    fun testContinueShopping(){
        val productsPage = LoginPage(page)
            .login(TestData.Users.STANDARD_USER, TestData.Passwords.PASSWORD)

        productsPage.openCart().continueShopping()
    }

    @Test
    @DisplayName("Verify navigation from Cart page to Checkout:Information page")
    fun testCheckout() {
        val productsPage = LoginPage(page)
            .login(TestData.Users.STANDARD_USER, TestData.Passwords.PASSWORD)

        productsPage.openCart().navigateToCheckoutInformation()
    }

    @Test
    @DisplayName("Remove item from cart on cart page")
    fun removeItemFromCartAtCartPage(){
        val productsPage = LoginPage(page)
            .login(TestData.Users.STANDARD_USER, TestData.Passwords.PASSWORD)

        val productFromList = productsPage.getProductDetails()
        productsPage.addToCart(productFromList)

        val cartPage = productsPage.openCart()
        cartPage.removeItemFromCart(productFromList)
    }

}
