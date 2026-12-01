package pages

import com.microsoft.playwright.Locator
import com.microsoft.playwright.Page
import com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat
import dto.ProductContext
import io.qameta.allure.Step

class CartPage(page: Page) : BasePage(page) {

    private val cartContainer = page.locator("[data-test='cart-contents-container']")
    private val continueShoppingBtn = page.locator("[data-test='continue-shopping']")
    private val checkoutBtn = page.locator("[data-test='checkout']")

    @Step("Assert cart page is visible")
    fun assertCartPageIsLoaded(): CartPage {
        assertThat(cartContainer).isVisible()
        assertThat(continueShoppingBtn).isVisible()
        assertThat(checkoutBtn).isVisible()
        return this
    }

    @Step("Assert that cart is empty")
    fun assertThatCartIsEmpty() {
        assertThat(itemContainer).hasCount(0)

    }

    @Step("Navigate to Checkout:Information page")
    fun navigateToCheckoutInformation(): CheckoutInformationPage{
        checkoutBtn.click()

        return CheckoutInformationPage(page).assertCheckoutInfPageIsLoaded()
    }

    @Step("Remove item from cart: {product.dto.title}")
    fun removeItemFromCart(product: ProductContext) {
        val cartItemLocator = itemContainer.filter(
            Locator.FilterOptions().setHasText(product.dto.title)
        )

        cartItemLocator.locator(itemRemoveBtn).click()

        assertThat(cartIconCounter).isHidden()
        assertThat(cartItemLocator).hasCount(0)
    }

    @Step("Click on continue-shopping")
    fun continueShopping(): ProductsPage{
        continueShoppingBtn.click()

        return ProductsPage(page).assertProductsPageIsLoaded()
    }


}
