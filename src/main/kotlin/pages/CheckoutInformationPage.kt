package pages

import com.microsoft.playwright.Page
import com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat
import io.qameta.allure.Step

class CheckoutInformationPage(page: Page) : BasePage(page) {

    private val checkoutInfContainer = page.locator("[data-test='checkout-info-container']")
    private val firstNameField = page.locator("[data-test='firstName']")
    private val lastNameField = page.locator("[data-test='lastName']")
    private val postalCodeField = page.locator("[data-test='postalCode']")

    private val continueBtn = page.locator("[data-test='continue']")
    private val errorContainer = page.locator("[data-test='error']")


    @Step("Assert checkout: Information page is visible")
    fun assertCheckoutInfPageIsLoaded(): CheckoutInformationPage {
        assertThat(checkoutInfContainer).isVisible()
        return this
    }

    @Step("Assert checkout Information form error message")
    fun assertCheckoutInfFormErrorMessage(firstName: String, lastName: String, postalCode: String,error: String): CheckoutInformationPage {
        firstNameField.fill(firstName)
        lastNameField.fill(lastName)
        postalCodeField.fill(postalCode)

        continueBtn.click()

        assertThat(errorContainer).containsText(error)
         return this
    }

}
