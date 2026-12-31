# Selenium With Java: Complete Practical Workbook

Practical Workbook: WebDriver, Web Elements, Waits & Framework Basics

Practice application: https://the-internet.herokuapp.com/

Technology baseline: Java 17, Selenium 4, Maven and TestNG. Examples use Chrome; adapt the driver setup for other browsers.

This workbook is organised as hands-on exercises. Each exercise identifies the concept, practice page, code and key learning point.

Sections 1-28 are the original workbook. Sections 29-52 add the commands and topics the original only listed or did not cover. Code in sections 29-52 targets Selenium 4.27.0, TestNG 7.10.2 and Java 17.

## Contents

Each row gives a one-line definition, the key API elements with their Java type (class · interface · abstract class · enum · annotation type), and the primary methods used.

---

### Sections 1 – 28 · Core Workbook

| # | Topic | Definition | Key API (Java Type) | Key Methods / Attributes |
|---|-------|-----------|---------------------|--------------------------|
| 1 | Learning roadmap | Seven-stage guide from project setup to CI/CD | — | — |
| 2 | Project setup | Configure Maven with Selenium 4 and TestNG; write the first Chrome test | `WebDriver` *(interface)* · `ChromeDriver` *(class)* | `new ChromeDriver()` · `get(url)` · `quit()` |
| 3 | Browser commands | Navigate pages and control the browser window | `WebDriver` *(interface)* · `WebDriver.Navigation` *(nested interface)* · `WebDriver.Window` *(nested interface)* | `get()` · `navigate().to/back/forward/refresh()` · `manage().window().maximize()` · `close()` · `quit()` |
| 4 | Locators | Find elements in the DOM using one of eight location strategies; dynamic XPath patterns | `By` *(abstract class)* | `By.id/name/className/tagName/linkText/partialLinkText/cssSelector/xpath()` · `findElement()` · `findElements()` |
| 5 | WebElement methods | Interact with and read the state of a located HTML element | `WebElement` *(interface)* | `click()` · `sendKeys()` · `clear()` · `getText()` · `getAttribute()` · `getDomAttribute()` · `isDisplayed()` · `isEnabled()` · `isSelected()` · `getCssValue()` |
| 6 | Text boxes, buttons, checkboxes, radio | Interact with the most common HTML form controls | `WebElement` *(interface)* · `Keys` *(class)* | `sendKeys()` · `click()` · `isSelected()` · `clear()` · `Keys.ENTER` · `Keys.TAB` · `Keys.BACK_SPACE` |
| 7 | Dropdowns | Automate native `<select>` elements with the Select helper | `Select` *(class)* | `selectByVisibleText()` · `selectByValue()` · `selectByIndex()` · `getFirstSelectedOption()` · `isMultiple()` |
| 8 | Keyboard actions | Send key combinations and modifier keys to elements | `Keys` *(class, implements CharSequence)* · `Actions` *(class)* | `sendKeys(Keys.*)` · `keyDown()` · `keyUp()` · `Keys.chord()` · `perform()` |
| 9 | Mouse actions with Actions class | Hover, right-click, double-click and drag and drop | `Actions` *(class)* | `moveToElement()` · `contextClick()` · `doubleClick()` · `dragAndDrop()` · `clickAndHold()` · `release()` · `perform()` |
| 10 | JavaScript alerts | Handle browser `alert`, `confirm` and `prompt` dialogs | `Alert` *(interface)* · `WebDriver.TargetLocator` *(nested interface)* | `switchTo().alert()` · `accept()` · `dismiss()` · `getText()` · `sendKeys()` |
| 11 | Frames and iFrames | Switch the WebDriver context into an embedded frame or iframe | `WebDriver.TargetLocator` *(nested interface)* | `switchTo().frame(index/name/element)` · `switchTo().defaultContent()` · `switchTo().parentFrame()` |
| 12 | Multiple windows and tabs | Switch between browser windows and tabs by session handle | `WebDriver` *(interface)* · `WebDriver.TargetLocator` *(nested interface)* | `getWindowHandle()` · `getWindowHandles()` · `switchTo().window(handle)` · `close()` |
| 13 | Wait commands | Synchronise tests with asynchronous page behaviour | `WebDriverWait` *(class)* · `FluentWait<T>` *(class)* · `Wait<T>` *(interface)* · `ExpectedConditions` *(class)* | `wait.until()` · `implicitlyWait()` · `visibilityOfElementLocated()` · `elementToBeClickable()` · `alertIsPresent()` |
| 14 | Dynamic elements and common exceptions | Handle dynamic elements; understand and fix ten common runtime exceptions | `ExpectedConditions` *(class)* · `WebDriverException` *(class)* · `StaleElementReferenceException` *(class)* | `stalenessOf()` · `invisibilityOfElementLocated()` · `presenceOfElementLocated()` |
| 15 | Scrolling | Scroll the viewport by pixels or to a specific element | `JavascriptExecutor` *(interface)* · `Actions` *(class)* | `executeScript("window.scrollBy/scrollTo")` · `scrollByAmount()` · `scrollToElement()` |
| 16 | JavaScriptExecutor | Execute JavaScript in the browser context to interact beyond normal WebDriver | `JavascriptExecutor` *(interface)* | `executeScript(script, args)` · `executeAsyncScript(script, args)` |
| 17 | File upload and download | Upload a local file via `sendKeys`; configure the browser download directory | `WebElement` *(interface)* · `ChromeOptions` *(class)* | `sendKeys(absolutePath)` · `setExperimentalOption("prefs", map)` |
| 18 | Web tables | Read and search data inside HTML `<table>` elements | `WebElement` *(interface)* · `By` *(abstract class)* | `findElements(By.tagName("tr/td"))` · `getText()` · xpath `.//tr[td[...]]` |
| 19 | Screenshots | Capture the visible browser viewport as a PNG image and save it to disk | `TakesScreenshot` *(interface)* · `OutputType<X>` *(class)* | `getScreenshotAs(OutputType.FILE/BASE64/BYTES)` · `Files.copy()` |
| 20 | Cookies and browser storage | Add, read and delete cookies; access localStorage via JavaScript | `Cookie` *(class)* · `Cookie.Builder` *(nested class)* · `WebDriver.Options` *(nested interface)* | `addCookie()` · `getCookieNamed()` · `getCookies()` · `deleteCookieNamed()` · `deleteAllCookies()` |
| 21 | Browser options and capabilities | Configure launch arguments and page-load strategy before creating the driver | `ChromeOptions` *(class)* · `PageLoadStrategy` *(enum)* | `addArguments()` · `setPageLoadStrategy()` · `setAcceptInsecureCerts()` |
| 22 | TestNG essentials | TestNG lifecycle annotations, assertion helpers and data-driven tests | `Assert` *(class)* · `@Test` *(annotation type)* · `@BeforeMethod` / `@AfterMethod` *(annotation types)* · `@DataProvider` *(annotation type)* | `Assert.assertEquals/assertTrue()` · `@DataProvider` · `@BeforeMethod` · `@AfterMethod(alwaysRun=true)` |
| 23 | Page Object Model (POM) | Encapsulate page locators and actions in dedicated page classes | `By` *(abstract class)* · `PageFactory` *(class)* · `@FindBy` *(annotation type)* | `PageFactory.initElements()` · `@FindBy(id/css/xpath=...)` · `findElement()` |
| 24 | Selenium Grid and parallel execution | Route WebDriver commands to remote browsers; configure parallel TestNG runs | `RemoteWebDriver` *(class)* · `Capabilities` *(interface)* | `new RemoteWebDriver(url, capabilities)` · testng.xml `parallel="methods"` |
| 25 | Topics needing infrastructure | Reference: Grid, CI/CD, mobile, visual and performance testing require dedicated tooling | — | — |
| 26 | Interview Q&A | Short answers to common Selenium interview questions | — | — |
| 27 | Practical assignment checklist | Exercises to validate hands-on understanding of sections 1–24 | — | — |
| 28 | Reference pages | URL index for every practice page on the-internet.herokuapp.com | — | — |

---

### Sections 29 – 52 · Deep-Dive Extensions

| # | Topic | Definition | Key API (Java Type) | Key Methods / Attributes |
|---|-------|-----------|---------------------|--------------------------|
| 29 | Browser window commands | Read and set window size, position and display state | `WebDriver.Window` *(nested interface)* · `Dimension` *(class)* · `Point` *(class)* | `getSize()` · `setSize()` · `getPosition()` · `setPosition()` · `minimize()` · `fullscreen()` · `getPageSource()` |
| 30 | Selenium 4 locators | Relative locators by DOM position, combined strategies, and Shadow DOM entry | `RelativeLocator` *(class)* · `ByChained` *(class)* · `ByAll` *(class)* · `SearchContext` *(interface)* | `with(By).below/above/toLeftOf/toRightOf/near()` · `getShadowRoot()` |
| 31 | More WebElement methods | Additional element inspection APIs introduced in Selenium 4 | `WebElement` *(interface)* · `Rectangle` *(class)* | `getRect()` · `getAriaRole()` · `getAccessibleName()` · `getDomAttribute()` · `getDomProperty()` |
| 32 | Dropdowns (full API) | Full `Select` API including multi-select, deselect and custom non-`<select>` dropdowns | `Select` *(class)* | `getOptions()` · `getAllSelectedOptions()` · `deselectByVisibleText()` · `deselectAll()` |
| 33 | Actions API | Full Actions builder: sliders, wheel scroll, keyboard modifiers, offset moves, chaining | `Actions` *(class)* · `WheelInput` *(class)* · `WheelInput.ScrollOrigin` *(nested class)* | `dragAndDropBy()` · `scrollToElement()` · `scrollFromOrigin()` · `pause(Duration)` · `moveByOffset()` |
| 34 | Frames and nested frames | Navigate multi-level frame hierarchies by index, name and element | `WebDriver.TargetLocator` *(nested interface)* · `ExpectedConditions` *(class)* | `frameToBeAvailableAndSwitchToIt()` · `switchTo().frame()` · `parentFrame()` · `defaultContent()` |
| 35 | Windows and tabs | Open new tabs/windows from Selenium code; wait for a specific window count | `WindowType` *(enum)* · `ExpectedConditions` *(class)* | `switchTo().newWindow(WindowType.TAB/WINDOW)` · `numberOfWindowsToBe()` · `getWindowHandles()` stream |
| 36 | Alerts and Basic Auth | Explicit wait for alerts; HTTP Basic and Digest auth via `HasAuthentication` | `Alert` *(interface)* · `HasAuthentication` *(interface)* · `UsernameAndPassword` *(class)* · `Augmenter` *(class)* | `alertIsPresent()` · `register(predicate, credentials)` · `UsernameAndPassword.of()` · `augment(driver)` |
| 37 | Waits (full catalogue) | Complete `ExpectedConditions` catalogue; page-load and script timeouts; custom conditions | `WebDriverWait` *(class)* · `ExpectedConditions` *(class)* · `WebDriver.Timeouts` *(nested interface)* | `textToBePresentInElementLocated()` · `attributeToBe()` · `urlContains()` · `pageLoadTimeout()` · `scriptTimeout()` |
| 38 | Roadmap pages | Worked code for Dynamic Loading, Dynamic Controls, Stale Element, Infinite Scroll, Redirect, Floating Menu and Entry Ad | `WebDriverWait` *(class)* · `ExpectedConditions` *(class)* · `JavascriptExecutor` *(interface)* | `visibilityOfElementLocated()` · `stalenessOf()` · `scrollTo()` · `invisibilityOf()` |
| 39 | Common exceptions with fixes | Causes and fixes for the ten most common Selenium runtime exceptions; safe retry helper | `WebDriverException` *(class, base)* · `NoSuchElementException` · `StaleElementReferenceException` · `TimeoutException` · `ElementClickInterceptedException` and six more *(all classes)* | `scrollIntoView()` · custom `clickWithRetry(driver, locator, attempts)` |
| 40 | JavaScriptExecutor (full) | Async scripts, localStorage/sessionStorage read-write, computed CSS values | `JavascriptExecutor` *(interface)* | `executeAsyncScript()` · `localStorage.setItem/getItem/removeItem/clear()` · `getBoundingClientRect()` · `pageYOffset` |
| 41 | Files | Download verification, multi-file upload, hidden file input, drag-and-drop upload zone | `LocalFileDetector` *(class)* · `Files` *(class, java.nio.file)* | `setFileDetector(new LocalFileDetector())` · `Files.createTempDirectory()` · `Files.size()` · `Files.exists()` |
| 42 | Tables | Column sorting assertion, map keyed by header, pagination loop | `WebElement` *(interface)* · `Collections` *(class, java.util)* | `stream().map(WebElement::getText).toList()` · `Collections.sort()` · `stalenessOf()` |
| 43 | Screenshots | Element screenshot, Base64 for HTML reports, byte array for libraries, full-page on Firefox | `TakesScreenshot` *(interface)* · `FirefoxDriver` *(class)* · `OutputType<X>` *(class)* | `getScreenshotAs(OutputType.BASE64/BYTES)` · `getFullPageScreenshotAs()` |
| 44 | Browser options (full) | Multi-browser factory, common Chrome prefs, mobile emulation, proxy config | `ChromeOptions` / `FirefoxOptions` / `EdgeOptions` / `SafariOptions` *(classes)* · `Proxy` *(class)* | `setExcludeSwitches()` · mobile emulation map · `setProxy()` · `setAcceptInsecureCerts()` |
| 45 | CDP commands and PDF printing | Chrome DevTools Protocol via `executeCdpCommand` and typed DevTools API for geolocation, network throttling, screenshots and PDF printing | `ChromeDriver` *(class)* · `DevTools` *(class)* · `PrintOptions` *(class)* | `executeCdpCommand(method, params)` · `devTools.send()` · `devTools.addListener()` · `driver.print(PrintOptions)` |
| 46 | Page Object Model (full) | `BasePage` abstract class with wait helpers; fluent page returns; `PageFactory` and `@FindBy` | `BasePage` *(abstract class)* · `PageFactory` *(class)* · `@FindBy` *(annotation type)* | `PageFactory.initElements()` · `wait.until(visibilityOfElementLocated(...))` · fluent `return new NextPage(driver)` |
| 47 | TestNG advanced | Groups, priority, `dependsOnMethods`, `SoftAssert`, `@Parameters`, parallel `@DataProvider` | `SoftAssert` *(class)* · `@Parameters` *(annotation type)* · `@Optional` *(annotation type)* · `@DataProvider(parallel=true)` *(annotation type)* | `soft.assertAll()` · `@Test(groups, priority, dependsOnMethods, timeOut)` · `@Optional("default")` |
| 48 | TestNG listeners and retry | Screenshot-on-failure listener; `IRetryAnalyzer`; `IAnnotationTransformer` for global retry | `ITestListener` *(interface)* · `IRetryAnalyzer` *(interface)* · `IAnnotationTransformer` *(interface)* · `ITestResult` *(interface)* | `onTestFailure()` · `retry(ITestResult)` · `transform(ITestAnnotation, ...)` |
| 49 | ThreadLocal driver factory | Thread-safe WebDriver lifecycle enabling truly parallel test execution | `ThreadLocal<T>` *(class, java.lang)* | `ThreadLocal.set(driver)` · `ThreadLocal.get()` · `ThreadLocal.remove()` |
| 50 | Config, logging, reporting | Properties file with system-property override; Log4j2 logging; ExtentReports HTML report | `Properties` *(class, java.util)* · `Logger` *(interface, Log4j2)* · `ExtentReports` *(class)* · `ExtentSparkReporter` *(class)* | `props.load(InputStream)` · `LogManager.getLogger()` · `extent.createTest()` · `extent.flush()` |
| 51 | Selenium Grid 4, cloud, CI | Grid standalone/hub-node; Docker Compose; cloud providers; Maven CLI flags; GitHub Actions | `RemoteWebDriver` *(class)* · `LocalFileDetector` *(class)* | `setFileDetector()` · `new RemoteWebDriver(URI.toURL(), caps)` · `mvn test -Dbrowser=...` |
| 52 | Utility patterns | Broken link checker, broken images, auto-suggest, date picker, generic retry helper | `HttpClient` *(class, java.net.http)* · `HttpRequest` *(class)* · `HttpResponse<T>` *(interface)* · `Supplier<T>` *(functional interface, java.util.function)* | `client.send(request, handler)` · `response.statusCode()` · `window.getSelection()` |

---

### Sections 53 – 85 · Full Site Coverage

| # | Topic | Definition | Key API (Java Type) | Key Methods / Attributes |
|---|-------|-----------|---------------------|--------------------------|
| 53 | Challenging DOM | Table with regenerated IDs on every load; locate rows by cell text, not by ID | `WebElement` *(interface)* · `By` *(abstract class)* | xpath `.//tr[td[1][normalize-space()='...']]` · `findElements()` loop · `getDomAttribute("id")` |
| 54 | Disappearing Elements | Nav items that randomly appear or disappear; safely count with `findElements` | `WebElement` *(interface)* · `FluentWait<T>` *(class)* | `findElements()` (empty list = safe, never throws) · `fluentWait.until()` · `stream().anyMatch()` |
| 55 | Add/Remove Elements | Dynamically add Delete buttons and remove them all; count before and after | `WebElement` *(interface)* · `ArrayList` *(class, java.util)* | `findElements()` · `size()` · `click()` · `new ArrayList<>(list)` DOM snapshot |
| 56 | A/B Testing | Detect which page variant was served; write assertions valid for all variants | `WebElement` *(interface)* · `Cookie` *(class)* | `getText()` · `startsWith()` · `addCookie()` · `navigate().refresh()` |
| 57 | Notification Messages | Non-deterministic flash notifications; assert only on the invariant part of the text | `WebElement` *(interface)* · `ExpectedConditions` *(class)* | `visibilityOfElementLocated()` · `getText()` · close-button `click()` |
| 58 | Digest Authentication | HTTP Digest challenge-response auth handled at the browser level by Selenium 4 | `HasAuthentication` *(interface)* · `UsernameAndPassword` *(class)* · `Augmenter` *(class)* | `register(uri -> ..., UsernameAndPassword.of(user, pass))` · `new Augmenter().augment(driver)` |
| 59 | Exit Intent | Trigger an exit-intent overlay by firing a synthetic DOM mouse event from JavaScript | `JavascriptExecutor` *(interface)* · `ExpectedConditions` *(class)* | `executeScript("document.dispatchEvent(new MouseEvent('mouseleave', ...))")` · `visibilityOfElementLocated()` |
| 60 | Forgot Password | Submit a single-field password-reset form; verify the confirmation URL | `WebElement` *(interface)* · `ExpectedConditions` *(class)* | `sendKeys()` · `click()` · `urlContains("email_sent")` |
| 61 | Form Validation | HTML5 native validation messages shown by the browser; unreadable by `getText()` | `JavascriptExecutor` *(interface)* | `executeScript("return arguments[0].checkValidity()")` · `executeScript("return arguments[0].validationMessage")` |
| 62 | JavaScript onload error | Capture JavaScript errors that fire on page load using the CDP Log domain listener | `DevTools` *(class)* · `Log` *(CDP domain class)* | `devTools.send(Log.enable())` · `devTools.addListener(Log.entryAdded(), handler)` |
| 63 | jQuery UI Menus | Multi-level hover menu built with jQuery UI; each sub-menu revealed by hovering the parent | `Actions` *(class)* · `ExpectedConditions` *(class)* | `moveToElement()` · `elementToBeClickable()` · `urlContains()` |
| 64 | Accessibility Issues | Detect common accessibility defects (missing labels, low contrast, absent alt text) | `WebElement` *(interface)* · `JavascriptExecutor` *(interface)* | `getAriaRole()` · `getAccessibleName()` · `getDomAttribute("alt")` · `getComputedStyle(el).color` |
| 65 | Browser Permissions | Grant or deny browser permissions (geolocation, notifications) before the page requests them | `DevTools` *(class)* · `Browser` *(CDP class)* · `PermissionType` *(enum)* · `PermissionSetting` *(enum)* | `Browser.grantPermissions()` · `Browser.setPermission()` · `Browser.resetPermissions()` |
| 66 | Canvas | Draw on `<canvas>` via Actions; read pixel colour and export PNG via JavaScript | `Actions` *(class)* · `JavascriptExecutor` *(interface)* | `clickAndHold().moveByOffset(dx,dy).release()` · `ctx.getImageData()` · `canvas.toDataURL("image/png")` |
| 67 | SVG | Locate, click and inspect SVG elements in the DOM | `By` *(abstract class)* · `Actions` *(class)* · `JavascriptExecutor` *(interface)* | `By.cssSelector("circle/path/rect")` · `Actions.click(svgEl)` · `getBoundingClientRect()` · `getCssValue("fill")` |
| 68 | Native Dialog | Bypass the OS file-chooser dialog by sending the file path to a hidden `<input type="file">` | `WebElement` *(interface)* · `JavascriptExecutor` *(interface)* | `executeScript("style.display='block'")` · `sendKeys(absolutePath)` · `Files.createTempFile()` |
| 69 | Toasts | Wait for auto-appearing toast notifications; read text; wait for auto-dismiss | `ExpectedConditions` *(class)* · `FluentWait<T>` *(class)* | `visibilityOfElementLocated()` · `invisibilityOf()` · `pollingEvery(Duration.ofMillis(100))` |
| 70 | Pointer Events | Synthesise pointer events via the Actions API or dispatch raw `PointerEvent` from JavaScript | `Actions` *(class)* · `JavascriptExecutor` *(interface)* | `Actions.click()` · `executeScript("new PointerEvent('pointerdown',{pointerId:1,pointerType:'touch'})")` |
| 71 | Read-only Inputs | Verify `readonly` fields reject input; distinguish them from `disabled` fields | `WebElement` *(interface)* · `JavascriptExecutor` *(interface)* | `getDomAttribute("readonly")` · `getDomProperty("value")` · `executeScript("return arguments[0].readOnly")` |
| 72 | Responsive Layout | Resize the viewport to mobile, tablet and desktop breakpoints; assert visibility changes | `WebDriver.Window` *(nested interface)* · `Dimension` *(class)* | `setSize(new Dimension(w, h))` · `isDisplayed()` · screenshot per viewport |
| 73 | Shifting Content | Record element positions across reloads to detect layout shift | `WebElement` *(interface)* · `JavascriptExecutor` *(interface)* | `getLocation().getX()` · `navigate().refresh()` · `executeScript("return arguments[0].naturalWidth")` |
| 74 | Slow Resources and Failing API | `EAGER` strategy avoids blocking on slow third-party scripts; CDP detects network failures | `ChromeOptions` *(class)* · `PageLoadStrategy` *(enum)* · `Network` *(CDP class)* | `setPageLoadStrategy(PageLoadStrategy.EAGER)` · `Network.enable()` · `Network.loadingFailed()` |
| 75 | SPA Routing | Navigate single-page app routes; wait for a URL change rather than a page reload | `WebDriver` *(interface)* · `ExpectedConditions` *(class)* | `getCurrentUrl()` · `wait.until(d -> !d.getCurrentUrl().equals(prev))` · `urlToBe()` · `navigate().back()` |
| 76 | Subdirectories | Navigate status-code sub-pages; read actual HTTP status codes with Java `HttpClient` | `HttpClient` *(class, java.net.http)* · `HttpRequest` *(class)* · `HttpResponse<T>` *(interface)* | `HttpClient.newBuilder().followRedirects(NEVER).build()` · `client.send()` · `response.statusCode()` |
| 77 | Secure File Download | Authenticate before navigating a protected download page; verify the file on disk | `HasAuthentication` *(interface)* · `UsernameAndPassword` *(class)* · `WebDriverWait` *(class)* | `register(UsernameAndPassword.of())` · `Files.exists(path)` · `Files.size(path)` |
| 78 | Modern File Download | Intercept file response body with the CDP Network domain without disk I/O | `DevTools` *(class)* · `Network` *(CDP class)* | `Network.responseReceived()` · `Network.getResponseBody(requestId)` |
| 79 | Advanced Iframes | Switch into a TinyMCE iframe; edit `contenteditable` body; read content via `innerText` | `ExpectedConditions` *(class)* · `JavascriptExecutor` *(interface)* | `frameToBeAvailableAndSwitchToIt(By)` · `executeScript("return arguments[0].innerText")` · `defaultContent()` |
| 80 | Advanced Shadow DOM | Query multiple shadow roots; traverse nested host → shadow chains with `getShadowRoot()` | `SearchContext` *(interface)* · `WebElement` *(interface)* | `element.getShadowRoot()` · `shadowRoot.findElement(By.cssSelector(...))` · CSS selectors only |
| 81 | Chat and Live Updates | Poll element count for auto-updating lists; type and submit chat messages via keyboard | `WebDriverWait` *(class)* · `ExpectedConditions` *(class)* | `until(d -> d.findElements(By.cssSelector("li")).size() > n)` · `textToBePresentInElement()` · `sendKeys(Keys.ENTER)` |
| 82 | Cookie Consent | Pre-set a consent cookie to skip the banner; test accept and decline flows | `Cookie.Builder` *(nested class)* · `WebDriver.Options` *(nested interface)* | `new Cookie.Builder(name, value).path("/").build()` · `addCookie()` · `deleteAllCookies()` · `getCookieNamed()` |
| 83 | Locale and Time Zone | Override the browser timezone before page load using the CDP Emulation domain | `DevTools` *(class)* · `Emulation` *(CDP class)* | `Emulation.setTimezoneOverride("America/New_York")` · `executeScript("new Date().toLocaleString(...)")` |
| 84 | Two-Factor Login (TOTP) | Generate a TOTP OTP in the test and complete a 2FA login flow | `DefaultCodeGenerator` *(class, samstevens/totp)* · `SystemTimeProvider` *(class, samstevens/totp)* | `generator.generate(secret, timeStep)` · `sendKeys(otp)` · `urlContains("/secure")` |
| 85 | Large Form | Loop over all inputs to fill a large form without hard-coding individual locators | `WebElement` *(interface)* · `Select` *(class)* · `Keys` *(class)* | `findElements(By.cssSelector("input[type='text']"))` · `getDomAttribute("name")` · `selectByIndex(1)` · `Keys.TAB` |

---

### Sections 86 – 99 · Cucumber BDD

| # | Topic | Definition | Key API (Java Type) | Key Methods / Attributes |
|---|-------|-----------|---------------------|--------------------------|
| 86 | Cucumber and BDD — Introduction and Project Setup | BDD framework that maps plain-English Gherkin steps in `.feature` files to Java step definitions; Maven setup with `cucumber-java`, `cucumber-testng` and `cucumber-picocontainer` | `cucumber-java` *(library)* · `cucumber-testng` *(library)* · `cucumber-picocontainer` *(library)* | `pom.xml` dependencies · project folder structure |
| 87 | Gherkin Syntax and Feature Files | Plain-English test scenarios written with `Feature`, `Background`, `Scenario`, `Scenario Outline`, `Examples` and `Given/When/Then/And/But` keywords | Gherkin *(DSL)* | `Feature` · `Scenario` · `Scenario Outline` · `Examples` · `Background` · `@tag` · Doc strings · Data table rows |
| 88 | Step Definitions | Java methods annotated with `@Given/@When/@Then/@And/@But` that Cucumber maps to Gherkin steps using Cucumber Expressions | `@Given` · `@When` · `@Then` · `@And` · `@But` *(annotation types, io.cucumber.java.en)* | `{string}` · `{int}` · `{word}` · `{double}` · `{}` parameter types |
| 89 | Cucumber Runner | Class that wires feature files, step definition packages, tag filters and report plugins; `AbstractTestNGCucumberTests` for TestNG | `AbstractTestNGCucumberTests` *(class)* · `@CucumberOptions` *(annotation type)* | `features` · `glue` · `tags` · `plugin` · `monochrome` · `dryRun` attributes |
| 90 | Hooks | Methods that run before/after scenarios or steps; `Scenario` parameter gives access to name, status and attachment API | `@Before` · `@After` · `@BeforeStep` · `@AfterStep` · `@BeforeAll` · `@AfterAll` *(annotation types)* · `Scenario` *(interface)* | `scenario.isFailed()` · `scenario.attach(bytes, mimeType, name)` · `scenario.log()` · `order` attribute |
| 91 | Tags and Filtering | Label scenarios with `@tag` and use Boolean tag expressions to run specific subsets | Gherkin `@tag` *(annotation-style label)* | `-Dcucumber.filter.tags="@smoke and not @wip"` · `cucumber.properties` · `@CucumberOptions(tags=...)` |
| 92 | Scenario Outline and Data Tables | `Scenario Outline` drives one scenario template with multiple `Examples` rows; `DataTable` passes structured table data to a single step | `DataTable` *(class, io.cucumber.datatable)* | `asList()` · `asLists()` · `asMap()` · `asMaps()` · `<placeholder>` in outline steps |
| 93 | Background | Steps shared by every scenario in a feature; displayed in reports as ordinary steps; compared with `@Before` hooks | Gherkin `Background` *(keyword)* | Runs before each `Scenario` and `Scenario Outline` row in the same feature |
| 94 | Sharing State Between Step Definitions | PicoContainer injects the same `TestContext` instance into every step definition class within a scenario, eliminating the need for `ThreadLocal` or static fields | `TestContext` *(custom class)* · `PicoContainer` *(auto-detected DI library)* | Constructor injection · one context per scenario · `cucumber-picocontainer` on classpath |
| 95 | Page Object Model with Cucumber | Store page-object instances inside `TestContext` so all step definition classes access the same driver and page objects without re-instantiation | `TestContext` *(custom class)* · `LoginPage` / `SecureAreaPage` *(custom page classes)* | Page objects created in `TestContext` constructor · accessed via `ctx.loginPage.open()` etc. |
| 96 | Cucumber Reporting | Built-in HTML/JSON/JUnit XML reports; Extent Reports adapter; Allure integration with Cucumber 7 | `ExtentCucumberAdapter` *(class, grasshopper)* · `AllureCucumber7Jvm` *(class, io.qameta.allure)* | `plugin = {"html:...", "json:...", "junit:..."}` · `extent.properties` · `allure serve target/allure-results` |
| 97 | Parallel Execution with Cucumber | Run scenarios in parallel by overriding `@DataProvider(parallel=true)` in the TestNG runner; PicoContainer-managed `TestContext` per scenario makes parallelism thread-safe by design | `AbstractTestNGCucumberTests` *(class)* · `@DataProvider(parallel=true)` *(annotation type)* | `super.scenarios()` override · `data-provider-thread-count` in `testng.xml` · JUnit 5 `junit-platform.properties` |
| 98 | Custom Parameter Types | Map a step text fragment to a Java domain object using `@ParameterType`, making step definitions more type-safe than plain `{string}` | `@ParameterType` *(annotation type, io.cucumber.java)* | `@ParameterType("chrome\|firefox")` · method returns domain object · used as `{browser}` / `{user}` in step text |
| 99 | Cucumber with Selenium — Complete End-to-End Example | Full runnable example: feature file → step definitions → TestContext → POM → TestNG runner → Maven CLI execution | All Cucumber + Selenium APIs from §86–98 | `mvn test -Dcucumber.filter.tags="@smoke"` · `--dry-run` · `allure serve` |

| 100 | Cucumber Expressions — Optional, Alternation, Escaping | Optional text `(s)`, alternation `flight/car`, anonymous `{}` and ambiguous step prevention | Cucumber Expressions *(DSL)* | `(optional)` · `word1/word2` · `{}` anonymous · escaping `\{` |
| 101 | Regular Expressions in Step Definitions | Java regex in step definitions when character classes, anchors or lookaheads are needed | Java `Pattern` / `Matcher` *(classes)* | `^anchor$` · `(\d+)` · `(?<name>\w+)` · `(opt1|opt2)` |
| 102 | Doc Strings | Multi-line text block passed to a step via triple-quoted delimiter; optionally annotated with a content type | `DocString` *(class, io.cucumber.docstring)* | `docString.getContent()` · `docString.getContentType()` · indentation stripping |
| 103 | @DataTableType Transformer | Auto-converts DataTable rows into domain objects so step defs receive `List<MyClass>` instead of `List<Map<String,String>>` | `@DataTableType` *(annotation type, io.cucumber.java)* | method accepts `Map<String,String>` returns domain object |
| 104 | @DocStringType Transformer | Auto-converts a Doc String with a content-type annotation into a typed Java object such as `JsonNode` | `@DocStringType` *(annotation type, io.cucumber.java)* | method name matches content type; receives `String`, returns domain object |
| 105 | Scenario Outline — Advanced | Multiple tagged `Examples` blocks in one outline; running a single block by tag | Gherkin `Scenario Outline` / `Examples` *(keywords)* | Multiple `Examples:` blocks · `@tag` per block · `-Dcucumber.filter.tags` |
| 106 | Scenario Object — All Methods | Full API of the `Scenario` object injected into `@Before` and `@After` hooks | `Scenario` *(interface, io.cucumber.java)* | `getId()` · `getName()` · `getSourceTagNames()` · `getStatus()` · `isFailed()` · `log()` · `attach()` |
| 107 | Re-running Failed Scenarios | `@rerun:` plugin writes failed scenario locations; second run reads the file and retries only failures | `@rerun` *(Cucumber plugin)* | `plugin={"@rerun:target/rerun.txt"}` · `mvn test -Dcucumber.features="@target/rerun.txt"` |
| 108 | Pending and Undefined Steps | `PendingException` marks a step not-yet-implemented; `--dry-run` generates snippets for undefined steps | `PendingException` *(class, io.cucumber.java)* | `throw new PendingException()` · `--dry-run --snippets camelcase` · `cucumber.snippet-type` |
| 109 | Cucumber Configuration — Complete Reference | Full list of `cucumber.properties` keys, `@CucumberOptions` attributes and `-D` system property overrides | `cucumber.properties` *(configuration file)* | `cucumber.filter.tags` · `cucumber.glue` · `cucumber.plugin` · `cucumber.execution.dry-run` |
| 110 | Cucumber with Spring Boot | Share a Spring `ApplicationContext` across step definitions using `cucumber-spring` and `@CucumberContextConfiguration` | `@CucumberContextConfiguration` *(annotation type)* · `@SpringBootTest` *(annotation type)* · `@ScenarioScope` *(annotation type)* | `cucumber-spring` dep · config class · `@ScenarioScope` for per-scenario beans |
| 111 | Soft Assertions in Cucumber | Collect multiple assertion failures in one step and report them all at once using `SoftAssert` | `SoftAssert` *(class, TestNG)* | `soft.assertTrue()` · `soft.assertEquals()` · `soft.assertAll()` at step end |
| 112 | World Object Pattern | Per-scenario state holder (Cucumber community term) shared across step definition classes via PicoContainer | `World` *(custom class)* · `PicoContainer` *(auto-detected DI library)* | Constructor injection · `world.driver` · `world.wait(n)` · one instance per scenario |
| 113 | Cucumber Best Practices and Anti-patterns | Business-language Gherkin, independent scenarios, one behaviour per scenario, avoiding static WebDriver fields | — | Anti-pattern table: static fields · assertions in `@After` · `Thread.sleep()` · overly long features |
| 114 | Cucumber CI/CD Integration | GitHub Actions with tag filtering and failure rerun; Jenkins Cucumber Reports plugin; Maven Surefire config | `maven-surefire-plugin` *(Maven plugin)* | `mvn test -DcucumberTags=` · `cucumber.filter.tags` in CI · Jenkins Cucumber Reports plugin |




## 1. Learning roadmap

| Stage | Topics | Practice pages / outcome |
|---|---|---|
| 1. Foundations | Java project, WebDriver setup, browser commands | Any page on The Internet |
| 2. Elements | Locators, WebElement methods, text boxes, buttons, checkboxes, dropdowns | Inputs, Checkboxes, Dropdown, Login |
| 3. Interactions | Keyboard, mouse, alerts, frames, windows | Key Presses, Hovers, Context Menu, JavaScript Alerts, Frames, Windows |
| 4. Synchronisation | Implicit, explicit, fluent waits; dynamic content; stale elements | Dynamic Loading, Dynamic Controls, Dynamic Content, Stale Element |
| 5. Browser features | Navigation, JavaScriptExecutor, scrolling, cookies, screenshots | Redirect, Infinite Scroll, Floating Menu |
| 6. Files and data | Upload, download, tables, collections | Upload, Download, Tables |
| 7. Framework | TestNG, DataProvider, POM, assertions, parallel execution | Build a separate automation project |

Important: The practice site demonstrates browser interactions. TestNG, POM, DataProvider, Selenium Grid, reporting and CI/CD are framework or execution topics; implement them in your own project rather than expecting a dedicated page on the site.

## 2. Project setup

### 2.1 Maven dependencies

Create a Maven project in IntelliJ IDEA. Add the following dependencies to pom.xml. Check Maven Central for the latest compatible stable versions when starting a new project.

```xml
<properties>
    <maven.compiler.source>17</maven.compiler.source>
    <maven.compiler.target>17</maven.compiler.target>
    <project.build.sourceEncoding>UTF-8</project.build.sourceEncoding>
    <selenium.version>4.27.0</selenium.version>
    <testng.version>7.10.2</testng.version>
</properties>

<dependencies>
    <dependency>
        <groupId>org.seleniumhq.selenium</groupId>
        <artifactId>selenium-java</artifactId>
        <version>${selenium.version}</version>
    </dependency>
    <dependency>
        <groupId>org.testng</groupId>
        <artifactId>testng</artifactId>
        <version>${testng.version}</version>
        <scope>test</scope>
    </dependency>
</dependencies>
```

Selenium Manager (included with modern Selenium 4 releases) can manage browser drivers automatically in many standard setups. Keep Chrome or another supported browser installed.

### 2.2 First Selenium program

```java
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FirstTest {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        try {
            driver.get("https://the-internet.herokuapp.com/");
            System.out.println("Title: " + driver.getTitle());
            System.out.println("URL: " + driver.getCurrentUrl());
        } finally {
            driver.quit();
        }
    }
}
```

Remember: close() closes the current browser window; quit() ends the WebDriver session and closes all associated windows. Prefer quit() in test teardown.

## 3. Browser commands

| Command | Purpose |
|---|---|
| driver.get(url) | Open a URL |
| driver.getTitle() | Read page title |
| driver.getCurrentUrl() | Read current URL |
| driver.getPageSource() | Read page source |
| driver.navigate().to(url) | Navigate to a URL |
| driver.navigate().back() | Go back |
| driver.navigate().forward() | Go forward |
| driver.navigate().refresh() | Refresh page |
| driver.manage().window().maximize() | Maximise window |
| driver.manage().window().fullscreen() | Full-screen window |
| driver.manage().window().setSize(new Dimension(1200, 800)) | Set window size |
| driver.close() | Close current window |
| driver.quit() | End the whole session |

```java
driver.get("https://the-internet.herokuapp.com/");
driver.navigate().to("https://the-internet.herokuapp.com/login");
driver.navigate().back();
driver.navigate().forward();
driver.navigate().refresh();
```

## 4. Locators

Selenium's By class supports ID, name, class name, tag name, link text, partial link text, CSS selector and XPath. Prefer stable, unique attributes such as id or name; use CSS or XPath when needed.

| Locator | Example |
|---|---|
| ID | By.id("username") |
| Name | By.name("username") |
| Class name | By.className("radius") |
| Tag name | By.tagName("input") |
| Link text | By.linkText("Forgot Password?") |
| Partial link text | By.partialLinkText("Forgot") |
| CSS selector | By.cssSelector("input[name='username']") |
| XPath | By.xpath("//input[@name='username']") |

```java
driver.get("https://the-internet.herokuapp.com/login");

WebElement username = driver.findElement(By.id("username"));
WebElement password = driver.findElement(By.name("password"));
WebElement loginButton = driver.findElement(By.cssSelector("button.radius"));

username.sendKeys("tomsmith");
password.sendKeys("SuperSecretPassword!");
loginButton.click();
```

### 4.1 findElement() vs findElements()

- findElement() returns the first matching WebElement; if nothing matches, it throws NoSuchElementException.
- findElements() returns a List<WebElement>; if nothing matches, it returns an empty list.
```java
List<WebElement> links = driver.findElements(By.tagName("a"));
System.out.println("Number of links: " + links.size());

for (WebElement link : links) {
    System.out.println(link.getText());
}
```

### 4.2 Dynamic XPath examples

```java
// Exact attribute
//input[@name='username']

// Contains
//button[contains(@class,'radius')]

// Starts with
//input[starts-with(@id,'user')]

// Text match
//a[normalize-space()='Forgot Password?']

// Parent-child relationship
//form[@id='login']//button

// Following sibling
//label[normalize-space()='Username']/following-sibling::div//input
```

Avoid brittle absolute XPath such as /html/body/div[2]/div/... because small layout changes can break it.

## 5. WebElement methods

| Method | Purpose |
|---|---|
| click() | Click an element |
| sendKeys() | Type or send key input |
| clear() | Clear an editable field |
| getText() | Read visible text |
| getAttribute(name) | Read an attribute |
| getDomAttribute(name) | Read the DOM attribute |
| isDisplayed() | Check visibility |
| isEnabled() | Check enabled state |
| isSelected() | Check checkbox/radio/option selection |
| getTagName() | Read tag name |
| getCssValue(name) | Read computed CSS value |
| getLocation() / getSize() | Read position / dimensions |

```java
driver.get("https://the-internet.herokuapp.com/inputs");
WebElement input = driver.findElement(By.tagName("input"));

input.sendKeys("12345");
System.out.println(input.getAttribute("value"));
input.clear();
System.out.println("Displayed: " + input.isDisplayed());
System.out.println("Enabled: " + input.isEnabled());
```

## 6. Text boxes, buttons, checkboxes and radio buttons

### 6.1 Text input

```java
driver.get("https://the-internet.herokuapp.com/inputs");
WebElement field = driver.findElement(By.tagName("input"));
field.clear();
field.sendKeys("2026");
field.sendKeys(Keys.TAB);
```

### 6.2 Checkboxes

```java
driver.get("https://the-internet.herokuapp.com/checkboxes");
List<WebElement> boxes = driver.findElements(By.cssSelector("input[type='checkbox']"));

for (WebElement box : boxes) {
    if (!box.isSelected()) {
        box.click();
    }
}
```

### 6.3 Radio buttons

The Radio Buttons example on this practice site may not be present as a dedicated route in every version. The same Selenium pattern applies to any radio-button form.

```java
List<WebElement> radios =
    driver.findElements(By.cssSelector("input[type='radio']"));

for (WebElement radio : radios) {
    if (radio.isEnabled() && !radio.isSelected()) {
        radio.click();
        break;
    }
}
```

## 7. Dropdowns

Use Selenium's Select class only for native HTML <select> elements. It does not work for custom JavaScript dropdown widgets.

```java
import org.openqa.selenium.support.ui.Select;

driver.get("https://the-internet.herokuapp.com/dropdown");
WebElement dropdown = driver.findElement(By.id("dropdown"));
Select select = new Select(dropdown);

select.selectByVisibleText("Option 1");
// Alternatives:
// select.selectByValue("1");
// select.selectByIndex(2);

System.out.println(select.getFirstSelectedOption().getText());
System.out.println("Multiple: " + select.isMultiple());
```

## 8. Keyboard actions

```java
driver.get("https://the-internet.herokuapp.com/key_presses");
WebElement target = driver.findElement(By.id("target"));

target.sendKeys("Hello Selenium");
target.sendKeys(Keys.ENTER);
target.sendKeys(Keys.CONTROL, "a"); // On macOS, use Keys.COMMAND for Command+A
target.sendKeys(Keys.BACK_SPACE);

// Actions API
Actions actions = new Actions(driver);
actions.keyDown(Keys.SHIFT).sendKeys("selenium").keyUp(Keys.SHIFT).perform();
```

On macOS, the Command key is commonly used for system-level select-all shortcuts in browser text fields. For portable test logic, use the key combination appropriate to the browser and operating system under test.

## 9. Mouse actions with Actions class

```java
Actions actions = new Actions(driver);

// Hover
driver.get("https://the-internet.herokuapp.com/hovers");
WebElement image = driver.findElement(By.cssSelector(".figure"));
actions.moveToElement(image).perform();

// Right-click
driver.get("https://the-internet.herokuapp.com/context_menu");
WebElement hotSpot = driver.findElement(By.id("hot-spot"));
actions.contextClick(hotSpot).perform();

// Double-click (use an element on a page that supports it)
actions.doubleClick(targetElement).perform();

// Drag and drop
driver.get("https://the-internet.herokuapp.com/drag_and_drop");
WebElement source = driver.findElement(By.id("column-a"));
WebElement destination = driver.findElement(By.id("column-b"));
actions.dragAndDrop(source, destination).perform();
```

Actions operations generally require perform() to execute the queued interaction.

## 10. JavaScript alerts

```java
driver.get("https://the-internet.herokuapp.com/javascript_alerts");

// JavaScript alert
driver.findElement(By.xpath("//button[text()='Click for JS Alert']")).click();
Alert alert = driver.switchTo().alert();
System.out.println(alert.getText());
alert.accept();

// Confirm: accept or dismiss
driver.findElement(By.xpath("//button[text()='Click for JS Confirm']")).click();
driver.switchTo().alert().dismiss();

// Prompt: enter text
driver.findElement(By.xpath("//button[text()='Click for JS Prompt']")).click();
Alert prompt = driver.switchTo().alert();
prompt.sendKeys("Selenium");
prompt.accept();
```

## 11. Frames and iFrames

```java
driver.get("https://the-internet.herokuapp.com/frames");
driver.findElement(By.linkText("iFrame")).click();

// Switch by locator
driver.switchTo().frame(driver.findElement(By.id("mce_0_ifr")));

WebElement editor = driver.findElement(By.id("tinymce"));
editor.clear();
editor.sendKeys("Hello Selenium Frame");

// Return to main document
driver.switchTo().defaultContent();
```

Switch to a frame by index, name/id or WebElement. Use defaultContent() to return to the top-level page, and parentFrame() to move up one frame level.

## 12. Multiple windows and tabs

```java
driver.get("https://the-internet.herokuapp.com/windows");
String parent = driver.getWindowHandle();

driver.findElement(By.linkText("Click Here")).click();

for (String handle : driver.getWindowHandles()) {
    if (!handle.equals(parent)) {
        driver.switchTo().window(handle);
        System.out.println(driver.getTitle());
        driver.close();
    }
}
driver.switchTo().window(parent);
```

Window handles are session-specific identifiers. Do not assume the new window is always at index 1; compare handles or wait until the expected number of windows appears.

## 13. Wait commands

### 13.1 Implicit wait

```java
driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
```

Implicit wait applies globally to element-location calls. Avoid mixing large implicit waits with explicit waits because the combined timing can become difficult to predict.

### 13.2 Explicit wait

```java
WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

driver.get("https://the-internet.herokuapp.com/dynamic_loading/1");
driver.findElement(By.cssSelector("#start button")).click();

WebElement result = wait.until(
    ExpectedConditions.visibilityOfElementLocated(By.id("finish"))
);
System.out.println(result.getText());
```

### 13.3 Common ExpectedConditions

| Condition | Meaning |
|---|---|
| visibilityOfElementLocated | Element exists and is visible |
| presenceOfElementLocated | Element exists in the DOM |
| elementToBeClickable | Element is visible and enabled |
| invisibilityOfElementLocated | Element is hidden or absent |
| titleContains | Page title contains text |
| alertIsPresent | An alert is available |
| numberOfWindowsToBe | Wait for a specific window count |
| textToBePresentInElementLocated | Wait for text in an element |

### 13.4 Fluent wait

```java
Wait<WebDriver> fluentWait = new FluentWait<>(driver)
    .withTimeout(Duration.ofSeconds(15))
    .pollingEvery(Duration.ofMillis(500))
    .ignoring(NoSuchElementException.class);

WebElement element = fluentWait.until(d ->
    d.findElement(By.id("finish")).isDisplayed()
        ? d.findElement(By.id("finish")) : null
);
```

FluentWait lets you configure timeout, polling interval and ignored exceptions. WebDriverWait is a specialised FluentWait commonly used for explicit waits.

## 14. Dynamic elements and common exceptions

| Scenario | What to practise |
|---|---|
| Dynamic Content | Re-read changing text and elements |
| Dynamic Controls | Wait for add/remove and enable/disable changes |
| Disappearing Elements | Handle elements that may not appear |
| Stale Element Reference | Re-locate an element after DOM refresh |
| Challenging DOM | Use robust attributes and relationships |

```java
// Re-locate after the page updates; do not keep using a stale reference.
By message = By.id("message");

WebElement currentMessage = wait.until(
    ExpectedConditions.visibilityOfElementLocated(message)
);
System.out.println(currentMessage.getText());
```

Common exceptions: NoSuchElementException, StaleElementReferenceException, TimeoutException, ElementClickInterceptedException, ElementNotInteractableException, NoSuchWindowException and NoAlertPresentException. Diagnose the underlying condition before adding retries.

## 15. Scrolling

```java
JavascriptExecutor js = (JavascriptExecutor) driver;

// Scroll down by pixels
js.executeScript("window.scrollBy(0, 600);");

// Scroll to page bottom
js.executeScript("window.scrollTo(0, document.body.scrollHeight);");

// Scroll an element into view
WebElement element = driver.findElement(By.id("page-footer"));
js.executeScript("arguments[0].scrollIntoView({block:'center'});", element);

// Selenium wheel action (where supported)
new Actions(driver).scrollByAmount(0, 500).perform();
```

Prefer normal WebDriver interactions when possible. Use JavaScript scrolling when the page's layout or interaction requires it.

## 16. JavaScriptExecutor

```java
JavascriptExecutor js = (JavascriptExecutor) driver;

// Read document title
String title = (String) js.executeScript("return document.title;");

// Set value (use only when the test intentionally validates JS-driven behaviour)
js.executeScript("arguments[0].value='Test value';", input);

// Click via JavaScript only as a deliberate alternative
js.executeScript("arguments[0].click();", button);

// Highlight for debugging
js.executeScript(
    "arguments[0].style.border='3px solid red';", element
);
```

JavaScriptExecutor can bypass normal user interaction and browser actionability checks. Do not use JavaScript click as the default fix for a failing WebDriver click.

## 17. File upload and download

### 17.1 Upload

```java
driver.get("https://the-internet.herokuapp.com/upload");
WebElement fileInput = driver.findElement(By.id("file-upload"));
fileInput.sendKeys("/absolute/path/to/sample.txt");
driver.findElement(By.id("file-submit")).click();

WebElement uploaded = wait.until(
    ExpectedConditions.visibilityOfElementLocated(By.id("uploaded-files"))
);
System.out.println(uploaded.getText());
```

Upload works by sending an absolute local file path to an input[type=file]. The operating-system file chooser is not automated with sendKeys().

### 17.2 Download

Configure Chrome's download directory through browser options, trigger the download link, then verify the expected file exists and is non-empty. The download directory and browser preferences are environment-specific.

```java
Map<String, Object> prefs = new HashMap<>();
prefs.put("download.default_directory", "/absolute/path/to/downloads");
prefs.put("download.prompt_for_download", false);

ChromeOptions options = new ChromeOptions();
options.setExperimentalOption("prefs", prefs);
WebDriver driver = new ChromeDriver(options);
```

## 18. Web tables

```java
driver.get("https://the-internet.herokuapp.com/tables");

WebElement table = driver.findElement(By.id("table1"));
List<WebElement> rows = table.findElements(By.cssSelector("tbody tr"));

for (WebElement row : rows) {
    List<WebElement> cells = row.findElements(By.tagName("td"));
    for (WebElement cell : cells) {
        System.out.print(cell.getText() + " | ");
    }
    System.out.println();
}

// Example: locate a row by text and read its cells
WebElement matchingRow = table.findElement(
    By.xpath(".//tbody/tr[td[normalize-space()='Smith']]")
);
System.out.println(matchingRow.getText());
```

## 19. Screenshots

```java
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

File source = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
Files.copy(
    source.toPath(),
    Path.of("target", "screenshot.png"),
    StandardCopyOption.REPLACE_EXISTING
);
```

Create the target directory before copying if it does not exist. In a framework, capture screenshots on test failure and attach them to the report.

## 20. Cookies and browser storage

```java
driver.get("https://the-internet.herokuapp.com/");

Cookie cookie = new Cookie.Builder("automation", "selenium")
    .path("/")
    .isHttpOnly(true)
    .build();

driver.manage().addCookie(cookie);
System.out.println(driver.manage().getCookieNamed("automation"));
System.out.println(driver.manage().getCookies());

driver.manage().deleteCookieNamed("automation");
driver.manage().deleteAllCookies();
```

Cookies can only be added for the current domain. Navigate to the relevant domain first. Browser localStorage and sessionStorage can be inspected through JavaScriptExecutor.

## 21. Browser options and capabilities

```java
ChromeOptions options = new ChromeOptions();
options.addArguments("--start-maximized");
// options.addArguments("--headless=new");
// options.addArguments("--incognito");

WebDriver driver = new ChromeDriver(options);

// Page-load strategies: NORMAL, EAGER, NONE
options.setPageLoadStrategy(PageLoadStrategy.EAGER);
```

| Strategy | WebDriver navigation waits for |
|---|---|
| NORMAL | The page load event |
| EAGER | DOMContentLoaded |
| NONE | No page-load event; returns without waiting for it |

Set capabilities before creating the driver. Page-load strategy controls navigation readiness; it does not replace explicit waits for elements or application state.

## 22. TestNG essentials

### 22.1 TestNG test structure

```java
import org.testng.Assert;
import org.testng.annotations.*;

public class LoginTest {
    WebDriver driver;

    @BeforeMethod
    public void setUp() {
        driver = new ChromeDriver();
    }

    @Test
    public void validLoginDisplaysSecureArea() {
        driver.get("https://the-internet.herokuapp.com/login");
        driver.findElement(By.id("username")).sendKeys("tomsmith");
        driver.findElement(By.id("password")).sendKeys("SuperSecretPassword!");
        driver.findElement(By.cssSelector("button.radius")).click();

        Assert.assertTrue(
            driver.getCurrentUrl().contains("/secure"),
            "Expected secure page after successful login"
        );
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (driver != null) driver.quit();
    }
}
```

### 22.2 TestNG annotations

| Annotation | Purpose |
|---|---|
| @BeforeSuite / @AfterSuite | Once before / after the suite |
| @BeforeTest / @AfterTest | Before / after the relevant test tag in XML |
| @BeforeClass / @AfterClass | Before / after the class |
| @BeforeMethod / @AfterMethod | Before / after each @Test method |
| @Test | Marks a test method |
| @DataProvider | Supplies test data |
| @Parameters | Reads parameters from TestNG XML |

### 22.3 DataProvider

```java
@DataProvider(name = "loginData")
public Object[][] loginData() {
    return new Object[][] {
        {"tomsmith", "SuperSecretPassword!"},
        {"invalidUser", "invalidPassword"}
    };
}

@Test(dataProvider = "loginData")
public void loginWithMultipleUsers(String username, String password) {
    driver.get("https://the-internet.herokuapp.com/login");
    driver.findElement(By.id("username")).sendKeys(username);
    driver.findElement(By.id("password")).sendKeys(password);
    driver.findElement(By.cssSelector("button.radius")).click();
}
```

In a real framework, create a fresh browser session per test or per thread. Do not share one WebDriver instance across parallel tests.

## 23. Page Object Model (POM)

POM separates page locators and page actions from test assertions. Keep page objects focused on page behaviour; keep test intent and assertions in test classes.

### 23.1 LoginPage.java

```java
public class LoginPage {
    private final WebDriver driver;
    private final By username = By.id("username");
    private final By password = By.id("password");
    private final By loginButton = By.cssSelector("button.radius");
    private final By flashMessage = By.id("flash");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public void open() {
        driver.get("https://the-internet.herokuapp.com/login");
    }

    public void login(String user, String pass) {
        driver.findElement(username).sendKeys(user);
        driver.findElement(password).sendKeys(pass);
        driver.findElement(loginButton).click();
    }

    public String getMessage() {
        return driver.findElement(flashMessage).getText();
    }
}
```

### 23.2 Test using the page object

```java
@Test
public void validLogin() {
    LoginPage loginPage = new LoginPage(driver);
    loginPage.open();
    loginPage.login("tomsmith", "SuperSecretPassword!");
    Assert.assertTrue(loginPage.getMessage().contains("You logged into a secure area!"));
}
```

## 24. Selenium Grid and parallel execution

Selenium Grid routes WebDriver commands to remote browser instances. It is useful for distributed and cross-browser execution. Start a Grid separately, then create a RemoteWebDriver with the Grid URL and browser options.

```java
ChromeOptions options = new ChromeOptions();
WebDriver driver = new RemoteWebDriver(
    URI.create("http://localhost:4444").toURL(),
    options
);
```

For TestNG parallel execution, configure parallel="methods" or parallel="tests" in testng.xml and use ThreadLocal<WebDriver> or a well-designed driver factory so each thread owns its own driver. Grid capacity and browser availability must match the concurrency.

```xml
<suite name="SeleniumSuite" parallel="tests" thread-count="2">
    <test name="ChromeTests">
        <classes>
            <class name="tests.LoginTest"/>
        </classes>
    </test>
</suite>
```

## 25. Topics that need separate applications or infrastructure

| Topic | Why this site alone is not enough |
|---|---|
| Cross-browser testing | Run the same suite on Chrome, Firefox, Edge and Safari. |
| Selenium Grid | Requires Grid infrastructure or a cloud browser provider. |
| CI/CD | Requires a pipeline such as Jenkins or GitHub Actions. |
| Reporting and listeners | Requires framework configuration, e.g. TestNG listeners and a reporting library. |
| API testing | Use an API testing tool/library such as REST Assured; Selenium is for browser automation. |
| Mobile automation | Use Appium or another mobile automation stack. |
| Performance testing | Use a load-testing tool; Selenium is not a load-testing tool. |
| Visual testing | Use image comparison or a visual testing platform. |

## 26. Interview questions with short answers

**What is Selenium WebDriver?**   
A browser automation API that drives browsers through their supported automation interfaces.

**What is the difference between findElement and findElements?**   
findElement returns one match or throws; findElements returns a list, possibly empty.

**Which locator should you prefer?**   
A stable, unique ID or other robust attribute; choose CSS/XPath when needed.

**CSS selector vs XPath?**   
CSS selects by CSS patterns; XPath also supports text matching and traversing relationships in the DOM.

**Absolute vs relative XPath?**   
Absolute XPath starts at the document root; relative XPath starts from a matching context and is generally less brittle.

**How do you handle dynamic IDs?**   
Use stable attributes, contains/starts-with patterns, or relationships rather than hard-coded changing values.

**What is StaleElementReferenceException?**   
The referenced DOM element is no longer attached to the current DOM; locate it again.

**Implicit vs explicit wait?**   
Implicit wait applies to element searches globally; explicit wait polls for a specific condition.

**What is FluentWait?**   
A configurable wait with timeout, polling interval and ignored exceptions.

**Can implicit and explicit waits be mixed?**   
It is possible but generally discouraged because combined timing can be unpredictable.

**How do you handle an alert?**   
Switch to driver.switchTo().alert(), then accept, dismiss or read text.

**How do you switch to an iframe?**   
Use driver.switchTo().frame() with index, name/id or WebElement.

**How do you switch windows?**   
Use getWindowHandles() and switchTo().window(handle).

**How do you perform hover?**   
Use Actions.moveToElement(element).perform().

**How do you upload a file?**   
Send the absolute file path to an input[type=file].

**How do you handle downloads?**   
Configure the browser download directory and verify the downloaded file.

**What is JavaScriptExecutor?**   
An interface for executing JavaScript in the context of the current page.

**What is Page Object Model?**   
A design pattern that encapsulates page locators and page operations in page classes.

**What is DataProvider in TestNG?**   
An annotation that supplies multiple sets of data to a test method.

**Why should WebDriver not be shared across parallel threads?**   
WebDriver sessions are mutable and not thread-safe; isolate a driver per test/thread.

**close() vs quit()?**   
close closes the current window; quit ends the session and closes all associated windows.

**What is Page Load Strategy EAGER?**   
Navigation returns after DOMContentLoaded rather than waiting for the full load event.

**Does Selenium test APIs?**   
Selenium automates browsers; use an API testing library for direct API tests.

**Is Selenium suitable for performance testing?**   
No; use a dedicated load-testing tool for realistic load generation.

## 27. Practical assignment checklist

☐ Create a Maven project and launch Chrome.

☐ Print title and current URL; navigate back, forward and refresh.

☐ Automate login with valid and invalid credentials.

☐ Use all eight locator strategies on suitable page elements.

☐ Read all links from the home page using findElements().

☐ Select a dropdown option and verify the selected value.

☐ Select all unchecked checkboxes.

☐ Perform hover, right-click, double-click and drag-and-drop.

☐ Handle JavaScript alert, confirm and prompt.

☐ Switch into an iframe and return to the main page.

☐ Open a new window, verify its title and return to the parent.

☐ Use explicit waits on Dynamic Loading and Dynamic Controls.

☐ Handle a stale element by re-locating it.

☐ Scroll to an element and capture a screenshot.

☐ Upload a local file and verify its displayed name.

☐ Read table rows and find a record by cell text.

☐ Add and delete a cookie.

☐ Create a TestNG test with setup and teardown.

☐ Use DataProvider for multiple login combinations.

☐ Refactor login tests into Page Object Model classes.

☐ Run tests in parallel with isolated WebDriver instances.

☐ Run the suite on Selenium Grid or a cloud browser provider.

## 28. Reference pages

| Practice page | URL |
|---|---|
| Home | https://the-internet.herokuapp.com/ |
| Login | https://the-internet.herokuapp.com/login |
| Inputs | https://the-internet.herokuapp.com/inputs |
| Checkboxes | https://the-internet.herokuapp.com/checkboxes |
| Dropdown | https://the-internet.herokuapp.com/dropdown |
| Key Presses | https://the-internet.herokuapp.com/key_presses |
| Hovers | https://the-internet.herokuapp.com/hovers |
| Drag and Drop | https://the-internet.herokuapp.com/drag_and_drop |
| Context Menu | https://the-internet.herokuapp.com/context_menu |
| JavaScript Alerts | https://the-internet.herokuapp.com/javascript_alerts |
| Frames | https://the-internet.herokuapp.com/frames |
| Nested Frames | https://the-internet.herokuapp.com/nested_frames |
| Windows | https://the-internet.herokuapp.com/windows |
| Dynamic Loading | https://the-internet.herokuapp.com/dynamic_loading |
| Dynamic Controls | https://the-internet.herokuapp.com/dynamic_controls |
| Dynamic Content | https://the-internet.herokuapp.com/dynamic_content |
| Stale Element | https://the-internet.herokuapp.com/stale_element_reference |
| File Upload | https://the-internet.herokuapp.com/upload |
| File Download | https://the-internet.herokuapp.com/download |
| Tables | https://the-internet.herokuapp.com/tables |
| Infinite Scroll | https://the-internet.herokuapp.com/infinite_scroll |
| Redirect | https://the-internet.herokuapp.com/redirector |

Version note: Selenium APIs and browser behaviour can change. Confirm dependency versions and browser compatibility when creating a new project. Some practice-site routes may change or be unavailable; use the site's home page as the source of currently listed exercises.

End of workbook.

---

## 29. Browser window commands

The workbook lists these in a table only.

```java
driver.get("https://the-internet.herokuapp.com/");

// Page source
String source = driver.getPageSource();
System.out.println("Source length: " + source.length());

// Window size and position
Dimension size = driver.manage().window().getSize();
Point position = driver.manage().window().getPosition();
System.out.println("Size: " + size + ", position: " + position);

driver.manage().window().setSize(new Dimension(1200, 800));
driver.manage().window().setPosition(new Point(0, 0));

// Window state
driver.manage().window().maximize();
driver.manage().window().minimize();
driver.manage().window().fullscreen();

// getRect-style check after resize
Dimension afterResize = driver.manage().window().getSize();
System.out.println("Width after resize: " + afterResize.getWidth());
```

`getPageSource()` returns the current DOM serialised by the browser, not the original HTTP response. Use it for debugging, not for assertions on text. Read element text with `getText()` instead.

---

## 30. Selenium 4 locators

### 30.1 Relative locators

Relative locators find an element by its position next to another element. Use them when the target has no stable attribute but sits next to a labelled element.

```java
import static org.openqa.selenium.support.locators.RelativeLocator.with;

driver.get("https://the-internet.herokuapp.com/login");

WebElement username = driver.findElement(By.id("username"));
WebElement password = driver.findElement(By.id("password"));

// Element below another
WebElement belowUsername = driver.findElement(with(By.tagName("input")).below(username));
System.out.println(belowUsername.getAttribute("id"));          // password

// Element above another
WebElement aboveButton = driver.findElement(with(By.tagName("input")).above(By.cssSelector("button.radius")));
System.out.println(aboveButton.getAttribute("id"));            // password

// toLeftOf, toRightOf, near (within 50 px by default)
List<WebElement> nearPassword = driver.findElements(with(By.tagName("label")).near(password, 100));
nearPassword.forEach(e -> System.out.println(e.getText()));
```

Relative locators depend on layout. A responsive layout change can change the result, so prefer ids and names when they exist.

### 30.2 ByChained and ByAll

```java
// ByChained: find the first, then search inside it (like parent//child)
WebElement field = driver.findElement(
    new ByChained(By.id("login"), By.name("username")));

// ByAll: match any of several locators (like OR)
List<WebElement> inputs = driver.findElements(
    new ByAll(By.id("username"), By.id("password")));
System.out.println(inputs.size());                             // 2
```

### 30.3 Shadow DOM

An element inside a shadow root cannot be reached with `driver.findElement`. Get the shadow root first.

```java
driver.get("https://the-internet.herokuapp.com/shadowdom");

WebElement host = driver.findElement(By.cssSelector("my-paragraph"));
SearchContext shadowRoot = host.getShadowRoot();

// Only CSS selectors work inside a shadow root (no XPath)
WebElement slotText = shadowRoot.findElement(By.cssSelector("slot"));
System.out.println(slotText.getText());
```

Selenium 4 shadow root support accepts CSS selectors only. Use `By.cssSelector` inside `getShadowRoot()`.

---

## 31. More WebElement methods

```java
driver.get("https://the-internet.herokuapp.com/login");
WebElement button = driver.findElement(By.cssSelector("button.radius"));

// Position and size in one call
Rectangle rect = button.getRect();
System.out.println(rect.getX() + "," + rect.getY() + " " + rect.getWidth() + "x" + rect.getHeight());

// Accessibility properties
System.out.println("Role: " + button.getAriaRole());
System.out.println("Accessible name: " + button.getAccessibleName());

// Property vs attribute
WebElement user = driver.findElement(By.id("username"));
user.sendKeys("tomsmith");
System.out.println(user.getDomAttribute("value"));            // null: not in the HTML
System.out.println(user.getDomProperty("value"));             // tomsmith: live value
System.out.println(user.getAttribute("value"));               // tomsmith: property first, then attribute

// Search inside an element
WebElement form = driver.findElement(By.id("login"));
WebElement formButton = form.findElement(By.tagName("button"));

// Submit a form from any field in it
user.sendKeys(Keys.ENTER);                                    // preferred over submit()
// user.submit();                                             // works only inside a <form>
```

---

## 32. Dropdowns

### 32.1 Full Select API

```java
driver.get("https://the-internet.herokuapp.com/dropdown");
Select select = new Select(driver.findElement(By.id("dropdown")));

// List every option
for (WebElement option : select.getOptions()) {
    System.out.println(option.getText() + " | enabled=" + option.isEnabled());
}

select.selectByVisibleText("Option 1");
select.selectByValue("2");
select.selectByIndex(1);

System.out.println(select.getFirstSelectedOption().getText());
System.out.println(select.getAllSelectedOptions().size());
```

### 32.2 Multi-select

The site has no multi-select page. This pattern works on any `<select multiple>`.

```java
Select multi = new Select(driver.findElement(By.id("cars")));      // Pattern
if (multi.isMultiple()) {
    multi.selectByVisibleText("Volvo");
    multi.selectByVisibleText("Audi");
    System.out.println(multi.getAllSelectedOptions().size());      // 2

    multi.deselectByVisibleText("Volvo");
    multi.deselectAll();
}
```

### 32.3 Custom (non-`<select>`) dropdown

`Select` throws `UnexpectedTagNameException` for `<div>` or `<ul>` dropdowns. Click to open, then click the option.

```java
// Pattern
driver.findElement(By.cssSelector("[data-testid='country']")).click();
WebElement option = wait.until(ExpectedConditions.elementToBeClickable(
    By.xpath("//ul[@role='listbox']//li[normalize-space()='India']")));
option.click();
```

---

## 33. Actions API

```java
Actions actions = new Actions(driver);
```

### 33.1 Double-click

```java
driver.get("https://the-internet.herokuapp.com/");              // use any page with a dblclick handler
WebElement target = driver.findElement(By.tagName("h1"));
actions.doubleClick(target).perform();
// Double-clicking text selects the word. Read it with:
String selected = (String) ((JavascriptExecutor) driver)
    .executeScript("return window.getSelection().toString();");
System.out.println(selected);
```

### 33.2 Click and hold, move, release

```java
driver.get("https://the-internet.herokuapp.com/drag_and_drop");
WebElement a = driver.findElement(By.id("column-a"));
WebElement b = driver.findElement(By.id("column-b"));

actions.clickAndHold(a).moveToElement(b).release().perform();
```

The HTML5 drag-and-drop on this page does not always respond to native drag events. If the columns do not swap, use this JavaScript fallback:

```java
String dnd = """
    function simulate(src, dst) {
      const dt = new DataTransfer();
      src.dispatchEvent(new DragEvent('dragstart', {dataTransfer: dt, bubbles: true}));
      dst.dispatchEvent(new DragEvent('drop', {dataTransfer: dt, bubbles: true}));
      src.dispatchEvent(new DragEvent('dragend', {dataTransfer: dt, bubbles: true}));
    }
    simulate(arguments[0], arguments[1]);
    """;
((JavascriptExecutor) driver).executeScript(dnd, a, b);
```

### 33.3 Offsets and slider

```java
driver.get("https://the-internet.herokuapp.com/horizontal_slider");
WebElement slider = driver.findElement(By.cssSelector("input[type='range']"));
WebElement value = driver.findElement(By.id("range"));

// Keyboard is the most reliable way to move a slider
slider.click();
for (int i = 0; i < 5; i++) {
    slider.sendKeys(Keys.ARROW_RIGHT);
}
System.out.println(value.getText());                             // 2.5

// Mouse alternative
actions.clickAndHold(slider).moveByOffset(30, 0).release().perform();

// Drag by offset
actions.dragAndDropBy(slider, 20, 0).perform();
```

### 33.4 Scrolling with Actions

```java
driver.get("https://the-internet.herokuapp.com/large");
WebElement footer = driver.findElement(By.id("page-footer"));

// Scroll until the element is in view
actions.scrollToElement(footer).perform();

// Scroll by an amount from the viewport origin
WheelInput.ScrollOrigin origin = WheelInput.ScrollOrigin.fromViewport();
actions.scrollFromOrigin(origin, 0, 400).perform();
```

### 33.5 Pause and chaining

```java
driver.get("https://the-internet.herokuapp.com/hovers");
WebElement figure = driver.findElement(By.cssSelector(".figure"));
actions.moveToElement(figure)
       .pause(Duration.ofMillis(300))                            // let CSS transition finish
       .perform();
System.out.println(driver.findElement(By.cssSelector(".figcaption h5")).getText());
```

### 33.6 Keyboard modifiers

```java
Keys cmdOrCtrl = System.getProperty("os.name").toLowerCase().contains("mac") ? Keys.COMMAND : Keys.CONTROL;

driver.get("https://the-internet.herokuapp.com/inputs");
WebElement input = driver.findElement(By.tagName("input"));
input.sendKeys("12345");
input.sendKeys(Keys.chord(cmdOrCtrl, "a"));                      // select all
input.sendKeys(Keys.BACK_SPACE);
```

This also fixes the `Keys.CONTROL` / `Keys.COMMAND` note in section 8 by choosing the key at runtime.

---

## 34. Frames and nested frames

```java
// By index
driver.get("https://the-internet.herokuapp.com/iframe");
driver.switchTo().frame(0);
driver.switchTo().defaultContent();

// By id or name
driver.switchTo().frame("mce_0_ifr");
driver.switchTo().defaultContent();

// Wait until the frame is available, then switch
wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(By.id("mce_0_ifr")));
WebElement editor = driver.findElement(By.id("tinymce"));
editor.clear();
editor.sendKeys("Typed inside the frame");
driver.switchTo().defaultContent();
```

### Nested frames

```java
driver.get("https://the-internet.herokuapp.com/nested_frames");

driver.switchTo().frame("frame-top");
driver.switchTo().frame("frame-middle");
System.out.println(driver.findElement(By.id("content")).getText());   // MIDDLE

driver.switchTo().parentFrame();                                     // back to frame-top
driver.switchTo().frame("frame-right");
System.out.println(driver.findElement(By.tagName("body")).getText()); // RIGHT

driver.switchTo().defaultContent();                                  // back to the top document
driver.switchTo().frame("frame-bottom");
System.out.println(driver.findElement(By.tagName("body")).getText()); // BOTTOM
driver.switchTo().defaultContent();
```

`parentFrame()` moves up one level. `defaultContent()` moves to the top. Locators fail with `NoSuchElementException` if you forget which frame you are in.

---

## 35. Windows and tabs

### 35.1 Open a new tab or window from Selenium

```java
driver.get("https://the-internet.herokuapp.com/");
String original = driver.getWindowHandle();

driver.switchTo().newWindow(WindowType.TAB);                     // switches to it automatically
driver.get("https://the-internet.herokuapp.com/login");
System.out.println(driver.getTitle());

driver.close();                                                  // close the new tab
driver.switchTo().window(original);                              // switch back
```

### 35.2 Wait for a window opened by the page

```java
driver.get("https://the-internet.herokuapp.com/windows");
String parent = driver.getWindowHandle();

driver.findElement(By.linkText("Click Here")).click();
wait.until(ExpectedConditions.numberOfWindowsToBe(2));

String child = driver.getWindowHandles().stream()
    .filter(h -> !h.equals(parent))
    .findFirst()
    .orElseThrow();

driver.switchTo().window(child);
Assert.assertEquals(driver.findElement(By.tagName("h3")).getText(), "New Window");
driver.close();
driver.switchTo().window(parent);
```

### 35.3 Switch by title

```java
public static void switchToWindowByTitle(WebDriver driver, String title) {
    for (String handle : driver.getWindowHandles()) {
        driver.switchTo().window(handle);
        if (driver.getTitle().equals(title)) {
            return;
        }
    }
    throw new NoSuchWindowException("No window with title: " + title);
}
```

---

## 36. Alerts and Basic Auth

### 36.1 Wait for an alert

```java
driver.get("https://the-internet.herokuapp.com/javascript_alerts");
driver.findElement(By.xpath("//button[text()='Click for JS Alert']")).click();

Alert alert = wait.until(ExpectedConditions.alertIsPresent());
Assert.assertEquals(alert.getText(), "I am a JS Alert");
alert.accept();

Assert.assertEquals(driver.findElement(By.id("result")).getText(),
    "You successfully clicked an alert");
```

### 36.2 Check that no alert is present

```java
try {
    driver.switchTo().alert();
    Assert.fail("Alert should not be present");
} catch (NoAlertPresentException expected) {
    // expected
}
```

### 36.3 HTTP Basic Auth

The browser dialog for Basic Auth is not a JavaScript alert, so `switchTo().alert()` does not work. Two options:

```java
// Option 1: credentials in the URL
driver.get("https://admin:admin@the-internet.herokuapp.com/basic_auth");
System.out.println(driver.findElement(By.tagName("p")).getText());

// Option 2: Selenium 4 HasAuthentication (Chromium and Firefox)
((HasAuthentication) driver).register(UsernameAndPassword.of("admin", "admin"));
driver.get("https://the-internet.herokuapp.com/basic_auth");
```

With `RemoteWebDriver`, wrap the driver first: `driver = new Augmenter().augment(driver);`.

---

## 37. Waits

### 37.1 Common ExpectedConditions with code

```java
driver.get("https://the-internet.herokuapp.com/dynamic_controls");

// elementToBeClickable
wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("#checkbox-example button"))).click();

// invisibilityOfElementLocated
wait.until(ExpectedConditions.invisibilityOfElementLocated(By.id("checkbox")));

// textToBePresentInElementLocated
wait.until(ExpectedConditions.textToBePresentInElementLocated(By.id("message"), "It's gone!"));

// titleContains
wait.until(ExpectedConditions.titleContains("The Internet"));

// urlContains / urlToBe
wait.until(ExpectedConditions.urlContains("dynamic_controls"));

// presenceOfAllElementsLocatedBy
List<WebElement> forms = wait.until(
    ExpectedConditions.presenceOfAllElementsLocatedBy(By.tagName("form")));

// attributeToBe / attributeContains
wait.until(ExpectedConditions.attributeToBe(By.cssSelector("#input-example input"), "type", "text"));
```

### 37.2 Page load and script timeouts

```java
driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
driver.manage().timeouts().scriptTimeout(Duration.ofSeconds(10));
```

A page that does not finish loading in time throws `TimeoutException` from `driver.get()`.

### 37.3 Wait for document.readyState

```java
public static void waitForPageLoad(WebDriver driver, Duration timeout) {
    new WebDriverWait(driver, timeout).until(d ->
        "complete".equals(((JavascriptExecutor) d).executeScript("return document.readyState")));
}
```

### 37.4 Custom wait with ignored exceptions

```java
WebDriverWait tolerant = new WebDriverWait(driver, Duration.ofSeconds(15));
tolerant.pollingEvery(Duration.ofMillis(250));
tolerant.ignoring(StaleElementReferenceException.class, NoSuchElementException.class);

String text = tolerant.until(d -> d.findElement(By.id("finish")).getText());
```

### 37.5 Wait for a custom condition

```java
// Wait until the element count reaches 5
wait.until(d -> d.findElements(By.cssSelector(".jscroll-added")).size() >= 5);

// Wait with a custom timeout message
wait.withMessage("Result list did not load").until(
    ExpectedConditions.visibilityOfElementLocated(By.id("results")));
```

---

## 38. Roadmap pages

### 38.1 Dynamic Loading

```java
driver.get("https://the-internet.herokuapp.com/dynamic_loading/2");   // element is added to the DOM
driver.findElement(By.cssSelector("#start button")).click();
WebElement finish = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("finish")));
Assert.assertEquals(finish.getText(), "Hello World!");
```

Page `/1` hides the element and page `/2` adds it later. `visibilityOfElementLocated` works for both. `presenceOfElementLocated` would pass early on `/1`.

### 38.2 Dynamic Controls

```java
driver.get("https://the-internet.herokuapp.com/dynamic_controls");

// Remove and add a checkbox
driver.findElement(By.cssSelector("#checkbox-example button")).click();
wait.until(ExpectedConditions.invisibilityOfElementLocated(By.id("checkbox")));
Assert.assertEquals(driver.findElement(By.id("message")).getText(), "It's gone!");

driver.findElement(By.cssSelector("#checkbox-example button")).click();
wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("checkbox")));

// Enable a disabled text box
WebElement input = driver.findElement(By.cssSelector("#input-example input"));
Assert.assertFalse(input.isEnabled());
driver.findElement(By.cssSelector("#input-example button")).click();
wait.until(ExpectedConditions.elementToBeClickable(input));
input.sendKeys("Now enabled");
```

### 38.3 Stale element

```java
driver.get("https://the-internet.herokuapp.com/dynamic_controls");
WebElement checkbox = driver.findElement(By.id("checkbox"));

driver.findElement(By.cssSelector("#checkbox-example button")).click();

// The old reference is removed from the DOM
wait.until(ExpectedConditions.stalenessOf(checkbox));

try {
    checkbox.isDisplayed();
} catch (StaleElementReferenceException e) {
    System.out.println("Stale, locate again");
}

driver.findElement(By.cssSelector("#checkbox-example button")).click();
WebElement fresh = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("checkbox")));
```

### 38.4 Infinite scroll

```java
driver.get("https://the-internet.herokuapp.com/infinite_scroll");
JavascriptExecutor js = (JavascriptExecutor) driver;

int before = driver.findElements(By.cssSelector(".jscroll-added")).size();
for (int i = 0; i < 3; i++) {
    int current = driver.findElements(By.cssSelector(".jscroll-added")).size();
    js.executeScript("window.scrollTo(0, document.body.scrollHeight);");
    wait.until(d -> d.findElements(By.cssSelector(".jscroll-added")).size() > current);
}
int after = driver.findElements(By.cssSelector(".jscroll-added")).size();
Assert.assertTrue(after > before, "More content should load after scrolling");
```

### 38.5 Redirect and status codes

```java
driver.get("https://the-internet.herokuapp.com/redirector");
driver.findElement(By.id("redirect")).click();
wait.until(ExpectedConditions.urlContains("/status_codes"));
Assert.assertTrue(driver.getCurrentUrl().endsWith("/status_codes"));

driver.findElement(By.linkText("200")).click();
Assert.assertTrue(driver.findElement(By.tagName("p")).getText().contains("200 status code"));
```

Selenium cannot read the HTTP status of a navigation. Use `java.net.http.HttpClient` (see section 52.1) or the CDP network commands (section 45).

### 38.6 Floating menu

```java
driver.get("https://the-internet.herokuapp.com/floating_menu");
WebElement menu = driver.findElement(By.id("menu"));

((JavascriptExecutor) driver).executeScript("window.scrollTo(0, document.body.scrollHeight);");
Assert.assertTrue(menu.isDisplayed(), "Floating menu stays visible after scrolling");
menu.findElement(By.linkText("About")).click();
Assert.assertTrue(driver.getCurrentUrl().endsWith("#about"));
```

### 38.7 Dynamic content

```java
driver.get("https://the-internet.herokuapp.com/dynamic_content");
String before = driver.findElement(By.cssSelector("#content .large-10")).getText();

driver.navigate().refresh();                                        // locate again after refresh
String after = driver.findElement(By.cssSelector("#content .large-10")).getText();

System.out.println("Changed: " + !before.equals(after));
```

Avoid asserting on this content. Use it to practise re-reading a value after the DOM changes.

### 38.8 Modal dialog (Entry Ad)

```java
driver.get("https://the-internet.herokuapp.com/entry_ad");
WebElement modal = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("modal")));
modal.findElement(By.cssSelector(".modal-footer p")).click();
wait.until(ExpectedConditions.invisibilityOf(modal));
```

---

## 39. Common exceptions with fixes

| Exception | Typical cause | Fix |
|-----------|---------------|-----|
| `NoSuchElementException` | Wrong locator, element not yet loaded, wrong frame | Check the locator, wait for presence, switch to the frame |
| `StaleElementReferenceException` | Element replaced after DOM refresh | Locate again, or wait with `stalenessOf` and re-find |
| `TimeoutException` | Condition never became true | Check the condition and locator before raising the timeout |
| `ElementClickInterceptedException` | Another element (overlay, sticky header) covers the target | Wait for the overlay to disappear, or scroll the element to the centre |
| `ElementNotInteractableException` | Element hidden, disabled or zero-size | Wait for `elementToBeClickable`, check CSS display |
| `NoSuchWindowException` | Window already closed, or a stale handle | Re-read `getWindowHandles()` |
| `NoAlertPresentException` | Switched before the alert appeared | Use `alertIsPresent()` |
| `NoSuchFrameException` | Wrong frame name or index | Use `frameToBeAvailableAndSwitchToIt` |
| `UnexpectedTagNameException` | `Select` used on a non-`<select>` | Use click-based custom dropdown handling |
| `InvalidSelectorException` | Malformed XPath or CSS | Test the selector in browser DevTools first |

### 39.1 ElementClickIntercepted: fix by scrolling

```java
WebElement button = driver.findElement(By.id("submit"));
try {
    button.click();
} catch (ElementClickInterceptedException e) {
    ((JavascriptExecutor) driver)
        .executeScript("arguments[0].scrollIntoView({block:'center'});", button);
    wait.until(ExpectedConditions.elementToBeClickable(button)).click();
}
```

### 39.2 Safe click helper that retries stale elements

```java
public static void clickWithRetry(WebDriver driver, By locator, int attempts) {
    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    for (int i = 1; i <= attempts; i++) {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
            return;
        } catch (StaleElementReferenceException e) {
            if (i == attempts) throw e;                          // do not hide a real problem
        }
    }
}
```

Retry only on `StaleElementReferenceException`. Retrying on every exception hides real failures.

---

## 40. JavaScriptExecutor

### 40.1 Async script

`executeAsyncScript` waits until the script calls the callback, which is always the last argument.

```java
driver.manage().timeouts().scriptTimeout(Duration.ofSeconds(5));
JavascriptExecutor js = (JavascriptExecutor) driver;

Object result = js.executeAsyncScript("""
    const callback = arguments[arguments.length - 1];
    setTimeout(() => callback('finished after delay'), 1000);
    """);
System.out.println(result);
```

### 40.2 Local and session storage

```java
driver.get("https://the-internet.herokuapp.com/");
JavascriptExecutor js = (JavascriptExecutor) driver;

js.executeScript("window.localStorage.setItem('theme', 'dark');");
js.executeScript("window.sessionStorage.setItem('step', '1');");

String theme = (String) js.executeScript("return window.localStorage.getItem('theme');");
Long length = (Long) js.executeScript("return window.localStorage.length;");
System.out.println(theme + ", items: " + length);

js.executeScript("window.localStorage.removeItem('theme');");
js.executeScript("window.localStorage.clear();");
js.executeScript("window.sessionStorage.clear();");
```

Storage is per origin. Load a page from the target origin before reading it.

### 40.3 Read computed values

```java
Long scrollY = (Long) js.executeScript("return window.pageYOffset;");
Boolean inView = (Boolean) js.executeScript("""
    const r = arguments[0].getBoundingClientRect();
    return r.top >= 0 && r.bottom <= window.innerHeight;
    """, element);
```

---

## 41. Files

### 41.1 Download and verify

```java
Path downloadDir = Files.createTempDirectory("downloads");

Map<String, Object> prefs = new HashMap<>();
prefs.put("download.default_directory", downloadDir.toAbsolutePath().toString());
prefs.put("download.prompt_for_download", false);
prefs.put("safebrowsing.enabled", true);

ChromeOptions options = new ChromeOptions();
options.setExperimentalOption("prefs", prefs);
WebDriver driver = new ChromeDriver(options);

try {
    driver.get("https://the-internet.herokuapp.com/download");
    WebElement link = driver.findElement(By.cssSelector(".example a"));
    String fileName = link.getText();
    link.click();

    // Wait for the file to appear and finish (Chrome writes .crdownload first)
    new WebDriverWait(driver, Duration.ofSeconds(20)).until(d -> {
        Path file = downloadDir.resolve(fileName);
        try {
            return Files.exists(file) && Files.size(file) > 0
                && !Files.exists(downloadDir.resolve(fileName + ".crdownload"));
        } catch (IOException e) {
            return false;
        }
    });

    Assert.assertTrue(Files.size(downloadDir.resolve(fileName)) > 0);
} finally {
    driver.quit();
}
```

For a remote Grid or cloud browser, the file is on the remote machine. Use the provider's download API instead.

### 41.2 Upload multiple files

Works when the input has the `multiple` attribute. Separate paths with a newline.

```java
Path f1 = Files.createTempFile("a", ".txt");
Path f2 = Files.createTempFile("b", ".txt");

WebElement input = driver.findElement(By.cssSelector("input[type='file'][multiple]"));   // Pattern
input.sendKeys(f1.toAbsolutePath() + "\n" + f2.toAbsolutePath());
```

When the driver runs on a remote machine, wrap it so Selenium uploads the file first:

```java
((RemoteWebDriver) driver).setFileDetector(new LocalFileDetector());
```

### 41.3 Hidden file input

```java
WebElement hidden = driver.findElement(By.cssSelector("input[type='file']"));
((JavascriptExecutor) driver).executeScript(
    "arguments[0].style.display='block'; arguments[0].style.visibility='visible';", hidden);
hidden.sendKeys("/absolute/path/to/file.pdf");
```

Hidden inputs that use `display:none` reject `sendKeys`. Unhide first, as above.

### 41.4 Drag-and-drop upload area

```java
// Pattern: most drop zones also contain a hidden input[type=file]. Send the path to it.
driver.findElement(By.cssSelector(".dropzone input[type='file']"))
      .sendKeys("/absolute/path/to/file.pdf");
```

---

## 42. Tables

### 42.1 Read a column and check sorting

```java
driver.get("https://the-internet.herokuapp.com/tables");

driver.findElement(By.cssSelector("#table1 th:nth-child(1)")).click();       // sort by Last Name

List<String> actual = driver.findElements(By.cssSelector("#table1 tbody tr td:nth-child(1)"))
    .stream().map(WebElement::getText).toList();

List<String> expected = new ArrayList<>(actual);
Collections.sort(expected);
Assert.assertEquals(actual, expected, "Last Name column should be sorted ascending");
```

### 42.2 Read the table into a map

```java
List<Map<String, String>> rows = new ArrayList<>();
List<String> headers = driver.findElements(By.cssSelector("#table1 thead th"))
    .stream().map(WebElement::getText).toList();

for (WebElement tr : driver.findElements(By.cssSelector("#table1 tbody tr"))) {
    List<WebElement> cells = tr.findElements(By.tagName("td"));
    Map<String, String> row = new LinkedHashMap<>();
    for (int i = 0; i < headers.size(); i++) {
        row.put(headers.get(i), cells.get(i).getText());
    }
    rows.add(row);
}
rows.forEach(System.out::println);
```

### 42.3 Find a value by another column

```java
String email = driver.findElement(By.xpath(
    "//table[@id='table1']//tr[td[1][normalize-space()='Smith']]/td[3]")).getText();
System.out.println(email);
```

### 42.4 Pagination

**Pattern**: loop until the Next button is disabled.

```java
List<String> all = new ArrayList<>();
while (true) {
    driver.findElements(By.cssSelector("table tbody tr td:first-child"))
          .forEach(e -> all.add(e.getText()));

    WebElement next = driver.findElement(By.cssSelector("button.next"));
    if (!next.isEnabled()) break;
    next.click();
    wait.until(ExpectedConditions.stalenessOf(driver.findElement(By.cssSelector("table tbody tr"))));
}
```

---

## 43. Screenshots

```java
// 1. Element screenshot
WebElement logo = driver.findElement(By.tagName("h1"));
File elementShot = logo.getScreenshotAs(OutputType.FILE);
Files.createDirectories(Path.of("target", "screenshots"));
Files.copy(elementShot.toPath(), Path.of("target", "screenshots", "heading.png"),
    StandardCopyOption.REPLACE_EXISTING);

// 2. Base64 (for embedding in an HTML report)
String base64 = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BASE64);

// 3. Bytes (for attaching to a report library)
byte[] bytes = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);

// 4. Full page, Firefox only
File fullPage = ((FirefoxDriver) driver).getFullPageScreenshotAs(OutputType.FILE);
```

### Reusable helper

```java
public static Path takeScreenshot(WebDriver driver, String name) {
    try {
        Path dir = Files.createDirectories(Path.of("target", "screenshots"));
        String stamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
        Path target = dir.resolve(name + "_" + stamp + ".png");
        File source = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        return Files.copy(source.toPath(), target, StandardCopyOption.REPLACE_EXISTING);
    } catch (IOException e) {
        throw new UncheckedIOException(e);
    }
}
```

For Chrome full-page capture, use the CDP command `Page.captureScreenshot` with `captureBeyondViewport` set to `true` (see section 45).

---

## 44. Browser options

### 44.1 Other browsers

```java
FirefoxOptions firefox = new FirefoxOptions();
firefox.addArguments("-headless");
WebDriver ff = new FirefoxDriver(firefox);

EdgeOptions edge = new EdgeOptions();
edge.addArguments("--headless=new");
WebDriver ed = new EdgeDriver(edge);

SafariOptions safari = new SafariOptions();
WebDriver sf = new SafariDriver(safari);       // macOS only. Run once: safaridriver --enable
```

### 44.2 Browser factory

```java
public static WebDriver createDriver(String browser, boolean headless) {
    return switch (browser.toLowerCase()) {
        case "chrome" -> {
            ChromeOptions o = new ChromeOptions();
            if (headless) o.addArguments("--headless=new");
            o.addArguments("--window-size=1920,1080");
            yield new ChromeDriver(o);
        }
        case "firefox" -> {
            FirefoxOptions o = new FirefoxOptions();
            if (headless) o.addArguments("-headless");
            yield new FirefoxDriver(o);
        }
        case "edge" -> {
            EdgeOptions o = new EdgeOptions();
            if (headless) o.addArguments("--headless=new");
            yield new EdgeDriver(o);
        }
        default -> throw new IllegalArgumentException("Unsupported browser: " + browser);
    };
}
```

### 44.3 Common Chrome options

```java
ChromeOptions options = new ChromeOptions();

// Accept self-signed certificates (test environments)
options.setAcceptInsecureCerts(true);

// Custom user agent
options.addArguments("--user-agent=Mozilla/5.0 (TestAutomation)");

// Disable notification and password prompts
Map<String, Object> prefs = new HashMap<>();
prefs.put("profile.default_content_setting_values.notifications", 2);
prefs.put("credentials_enable_service", false);
prefs.put("profile.password_manager_enabled", false);
options.setExperimentalOption("prefs", prefs);

// Hide the "controlled by automation" bar
options.setExcludeSwitches(List.of("enable-automation"));

// Window size for headless runs
options.addArguments("--window-size=1920,1080");

// Needed inside many Docker containers
options.addArguments("--no-sandbox", "--disable-dev-shm-usage");
```

### 44.4 Mobile emulation

```java
ChromeOptions mobile = new ChromeOptions();
mobile.setExperimentalOption("mobileEmulation", Map.of("deviceName", "Pixel 7"));
WebDriver driver = new ChromeDriver(mobile);
```

### 44.5 Proxy

```java
Proxy proxy = new Proxy();
proxy.setHttpProxy("proxy.company.com:8080");
proxy.setSslProxy("proxy.company.com:8080");
proxy.setNoProxy("localhost,127.0.0.1");

ChromeOptions options = new ChromeOptions();
options.setProxy(proxy);
```

---

## 45. Selenium 4: CDP commands and PDF printing

`ChromeDriver` and `EdgeDriver` expose `executeCdpCommand`. It takes the raw Chrome DevTools Protocol method name and a map of parameters, and does not depend on a version-specific package.

```java
ChromeDriver driver = new ChromeDriver();
```

### 45.1 Override geolocation

```java
driver.executeCdpCommand("Emulation.setGeolocationOverride",
    Map.of("latitude", 28.6139, "longitude", 77.2090, "accuracy", 100));
driver.get("https://the-internet.herokuapp.com/geolocation");
```

### 45.2 Block URLs (for example ads and analytics)

```java
driver.executeCdpCommand("Network.enable", Map.of());
driver.executeCdpCommand("Network.setBlockedURLs",
    Map.of("urls", List.of("*.png", "*analytics*")));
driver.get("https://the-internet.herokuapp.com/");
```

### 45.3 Throttle the network

```java
driver.executeCdpCommand("Network.emulateNetworkConditions", Map.of(
    "offline", false,
    "latency", 200,                         // ms
    "downloadThroughput", 500 * 1024 / 8,   // bytes per second
    "uploadThroughput", 250 * 1024 / 8));
```

### 45.4 Full-page screenshot in Chrome

```java
Map<String, Object> shot = driver.executeCdpCommand("Page.captureScreenshot",
    Map.of("format", "png", "captureBeyondViewport", true));
byte[] png = Base64.getDecoder().decode((String) shot.get("data"));
Files.write(Path.of("target", "full-page.png"), png);
```

### 45.5 Typed DevTools API (console and network listeners)

The typed API needs the version package that matches the Selenium and Chrome versions (for example `org.openqa.selenium.devtools.v131`). Update the import when you upgrade.

```java
DevTools devTools = driver.getDevTools();
devTools.createSession();
devTools.send(Log.enable());
devTools.addListener(Log.entryAdded(), entry ->
    System.out.println(entry.getLevel() + ": " + entry.getText()));
```

### 45.6 Print a page to PDF

```java
driver.get("https://the-internet.herokuapp.com/");

PrintOptions printOptions = new PrintOptions();
printOptions.setPageRanges("1-2");
printOptions.setOrientation(PrintOptions.Orientation.PORTRAIT);

Pdf pdf = driver.print(printOptions);
Files.write(Path.of("target", "page.pdf"), Base64.getDecoder().decode(pdf.getContent()));
```

Chrome supports `print` only in headless mode.

---

## 46. Page Object Model

### 46.1 BasePage

```java
public abstract class BasePage {
    protected final WebDriver driver;
    protected final WebDriverWait wait;

    protected BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    protected WebElement visible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected void click(By locator) {
        wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
    }

    protected void type(By locator, String text) {
        WebElement el = visible(locator);
        el.clear();
        el.sendKeys(text);
    }

    protected String textOf(By locator) {
        return visible(locator).getText();
    }
}
```

### 46.2 Page objects extending BasePage

```java
public class LoginPage extends BasePage {
    private final By username = By.id("username");
    private final By password = By.id("password");
    private final By loginButton = By.cssSelector("button.radius");
    private final By flash = By.id("flash");

    public LoginPage(WebDriver driver) { super(driver); }

    public LoginPage open() {
        driver.get("https://the-internet.herokuapp.com/login");
        return this;
    }

    public SecureAreaPage loginAs(String user, String pass) {
        type(username, user);
        type(password, pass);
        click(loginButton);
        return new SecureAreaPage(driver);              // login success returns the next page
    }

    public String message() { return textOf(flash); }
}

public class SecureAreaPage extends BasePage {
    private final By logout = By.cssSelector("a.button");
    public SecureAreaPage(WebDriver driver) { super(driver); }
    public LoginPage logout() { click(logout); return new LoginPage(driver); }
    public boolean isLoaded() { return driver.getCurrentUrl().contains("/secure"); }
}
```

Test:

```java
@Test
public void loginAndLogout() {
    SecureAreaPage secure = new LoginPage(driver).open().loginAs("tomsmith", "SuperSecretPassword!");
    Assert.assertTrue(secure.isLoaded());
    LoginPage login = secure.logout();
    Assert.assertTrue(login.message().contains("You logged out"));
}
```

### 46.3 PageFactory and @FindBy

```java
public class LoginPageFactory {
    @FindBy(id = "username")                 private WebElement username;
    @FindBy(id = "password")                 private WebElement password;
    @FindBy(css = "button.radius")           private WebElement loginButton;
    @FindBy(id = "flash")                    private WebElement flash;

    public LoginPageFactory(WebDriver driver) {
        PageFactory.initElements(driver, this);        // elements are looked up lazily on each use
    }

    public void login(String user, String pass) {
        username.sendKeys(user);
        password.sendKeys(pass);
        loginButton.click();
    }

    public String message() { return flash.getText(); }
}
```

`@FindBy` fields are lazy proxies. They look the element up on each call, which avoids many stale-element errors. Many teams prefer `By` fields (section 46.2) because they work better with explicit waits.

---

## 47. TestNG: groups, priority, dependencies, SoftAssert, parameters

### 47.1 Groups, priority, enabled, dependsOnMethods

```java
public class LoginTests extends BaseTest {

    @Test(groups = {"smoke", "login"}, priority = 1)
    public void validLogin() { /* ... */ }

    @Test(groups = {"regression", "login"}, priority = 2)
    public void invalidPassword() { /* ... */ }

    @Test(groups = "regression", dependsOnMethods = "validLogin")
    public void logoutAfterLogin() { /* skipped if validLogin fails */ }

    @Test(enabled = false)                    // temporarily skipped
    public void knownBug() { }

    @Test(invocationCount = 3, threadPoolSize = 1)
    public void repeatThree() { }

    @Test(timeOut = 30000)                    // fails if it runs longer than 30 s
    public void mustFinishQuickly() { }
}
```

Run only some groups from `testng.xml`:

```xml
<suite name="Suite">
  <test name="SmokeOnly">
    <groups>
      <run>
        <include name="smoke"/>
        <exclude name="broken"/>
      </run>
    </groups>
    <classes>
      <class name="tests.LoginTests"/>
    </classes>
  </test>
</suite>
```

Use `dependsOnMethods` sparingly. Independent tests are easier to run in parallel and to debug.

### 47.2 SoftAssert

```java
@Test
public void loginPageContent() {
    driver.get("https://the-internet.herokuapp.com/login");
    SoftAssert soft = new SoftAssert();                    // new instance per test

    soft.assertEquals(driver.getTitle(), "The Internet");
    soft.assertTrue(driver.findElement(By.id("username")).isDisplayed(), "Username shown");
    soft.assertTrue(driver.findElement(By.id("password")).isDisplayed(), "Password shown");
    soft.assertEquals(driver.findElement(By.tagName("h2")).getText(), "Login Page");

    soft.assertAll();                                      // reports every failed check at once
}
```

Without `assertAll()` the test passes even when checks failed.

### 47.3 @Parameters from testng.xml

```xml
<suite name="Suite">
  <parameter name="browser" value="chrome"/>
  <parameter name="baseUrl" value="https://the-internet.herokuapp.com"/>
  <test name="ChromeRun">
    <classes><class name="tests.ParamTest"/></classes>
  </test>
  <test name="FirefoxRun">
    <parameter name="browser" value="firefox"/>              <!-- overrides the suite value -->
    <classes><class name="tests.ParamTest"/></classes>
  </test>
</suite>
```

```java
public class ParamTest {
    WebDriver driver;

    @Parameters({"browser", "baseUrl"})
    @BeforeMethod
    public void setUp(String browser, @Optional("https://the-internet.herokuapp.com") String baseUrl) {
        driver = DriverFactory.createDriver(browser, false);
        driver.get(baseUrl);
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() { if (driver != null) driver.quit(); }
}
```

### 47.4 DataProvider from a file and in parallel

```java
@DataProvider(name = "loginCsv", parallel = true)
public Object[][] loginCsv() throws IOException {
    List<String> lines = Files.readAllLines(Path.of("src/test/resources/logins.csv"));
    return lines.stream().skip(1)                             // skip header
        .map(l -> l.split(","))
        .toArray(Object[][]::new);
}

@Test(dataProvider = "loginCsv")
public void loginFromCsv(String user, String pass, String expectedMessage) { /* ... */ }
```

`parallel = true` needs a separate driver for each thread (section 49).

---

## 48. TestNG listeners, retry, screenshot on failure

### 48.1 Listener that takes a screenshot on failure

```java
public class TestListener implements ITestListener {

    @Override
    public void onTestFailure(ITestResult result) {
        WebDriver driver = DriverManager.getDriver();           // from the ThreadLocal in section 49
        if (driver != null) {
            Path shot = ScreenshotUtil.takeScreenshot(driver, result.getName());
            System.out.println("Screenshot: " + shot);
        }
    }

    @Override
    public void onTestStart(ITestResult result) {
        System.out.println("START: " + result.getMethod().getMethodName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        System.out.println("PASS:  " + result.getMethod().getMethodName());
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        System.out.println("SKIP:  " + result.getMethod().getMethodName());
    }
}
```

Register it on a class:

```java
@Listeners(TestListener.class)
public class LoginTests extends BaseTest { }
```

or for the whole suite in `testng.xml`:

```xml
<suite name="Suite">
  <listeners>
    <listener class-name="listeners.TestListener"/>
  </listeners>
  ...
</suite>
```

### 48.2 Retry failed tests

```java
public class RetryAnalyzer implements IRetryAnalyzer {
    private int attempt = 0;
    private static final int MAX_RETRY = 2;

    @Override
    public boolean retry(ITestResult result) {
        return attempt++ < MAX_RETRY;
    }
}

@Test(retryAnalyzer = RetryAnalyzer.class)
public void flakyScenario() { }
```

To apply it to every test without editing each annotation:

```java
public class RetryTransformer implements IAnnotationTransformer {
    @Override
    public void transform(ITestAnnotation annotation, Class testClass,
                          Constructor testConstructor, Method testMethod) {
        annotation.setRetryAnalyzer(RetryAnalyzer.class);
    }
}
```

Register `RetryTransformer` as a listener in `testng.xml`. Retries hide flaky tests. Track the retry count and fix the cause of the flakiness.

---

## 49. ThreadLocal driver factory and parallel execution

### 49.1 DriverManager

```java
public final class DriverManager {
    private static final ThreadLocal<WebDriver> DRIVER = new ThreadLocal<>();

    private DriverManager() { }

    public static void start(String browser, boolean headless) {
        DRIVER.set(DriverFactory.createDriver(browser, headless));
        DRIVER.get().manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
    }

    public static WebDriver getDriver() { return DRIVER.get(); }

    public static void quit() {
        WebDriver d = DRIVER.get();
        if (d != null) {
            d.quit();
            DRIVER.remove();                       // avoid leaking the driver across pooled threads
        }
    }
}
```

### 49.2 BaseTest

```java
public class BaseTest {

    @Parameters({"browser"})
    @BeforeMethod(alwaysRun = true)
    public void setUp(@Optional("chrome") String browser) {
        boolean headless = Boolean.parseBoolean(System.getProperty("headless", "false"));
        DriverManager.start(browser, headless);
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        DriverManager.quit();
    }

    protected WebDriver driver() { return DriverManager.getDriver(); }
}
```

### 49.3 testng.xml for parallel execution

```xml
<suite name="ParallelSuite" parallel="methods" thread-count="4" data-provider-thread-count="4">
  <test name="All">
    <classes>
      <class name="tests.LoginTests"/>
      <class name="tests.TableTests"/>
    </classes>
  </test>
</suite>
```

| `parallel` value | Runs in parallel |
|------------------|------------------|
| `methods` | Individual `@Test` methods |
| `classes` | Test classes |
| `tests` | `<test>` blocks |
| `instances` | Instances of the same class |

Rules for parallel runs:
- Never keep the driver in a `static` field. Use the `ThreadLocal` above.
- Keep each test independent and use its own test data.
- The thread count must not exceed the browsers your machine or Grid can run.

---

## 50. Config file, logging, reporting

### 50.1 Properties file

`src/test/resources/config.properties`:

```properties
baseUrl=https://the-internet.herokuapp.com
browser=chrome
headless=false
timeout=10
```

```java
public final class Config {
    private static final Properties PROPS = new Properties();

    static {
        try (InputStream in = Config.class.getClassLoader().getResourceAsStream("config.properties")) {
            if (in == null) throw new IllegalStateException("config.properties not found");
            PROPS.load(in);
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    private Config() { }

    // A -D system property on the command line overrides the file
    public static String get(String key) {
        return System.getProperty(key, PROPS.getProperty(key));
    }

    public static int getInt(String key) { return Integer.parseInt(get(key)); }
}
```

Run with an override: `mvn test -Dbrowser=firefox -Dheadless=true`.

Never store passwords or tokens in this file. Read secrets from environment variables (`System.getenv("APP_PASSWORD")`) or a secrets manager.

### 50.2 Logging with Log4j2

Dependencies:

```xml
<dependency>
    <groupId>org.apache.logging.log4j</groupId>
    <artifactId>log4j-core</artifactId>
    <version>2.24.1</version>
</dependency>
<dependency>
    <groupId>org.apache.logging.log4j</groupId>
    <artifactId>log4j-api</artifactId>
    <version>2.24.1</version>
</dependency>
```

`src/test/resources/log4j2.xml`:

```xml
<?xml version="1.0" encoding="UTF-8"?>
<Configuration status="WARN">
  <Appenders>
    <Console name="Console" target="SYSTEM_OUT">
      <PatternLayout pattern="%d{HH:mm:ss.SSS} [%t] %-5level %c{1} - %msg%n"/>
    </Console>
    <File name="File" fileName="target/logs/test.log">
      <PatternLayout pattern="%d{ISO8601} [%t] %-5level %c - %msg%n"/>
    </File>
  </Appenders>
  <Loggers>
    <Root level="info">
      <AppenderRef ref="Console"/>
      <AppenderRef ref="File"/>
    </Root>
  </Loggers>
</Configuration>
```

```java
public class LoginPage extends BasePage {
    private static final Logger log = LogManager.getLogger(LoginPage.class);

    public SecureAreaPage loginAs(String user, String pass) {
        log.info("Logging in as {}", user);                  // never log the password
        type(username, user);
        type(password, pass);
        click(loginButton);
        return new SecureAreaPage(driver);
    }
}
```

### 50.3 ExtentReports (HTML report)

```xml
<dependency>
    <groupId>com.aventstack</groupId>
    <artifactId>extentreports</artifactId>
    <version>5.1.2</version>
</dependency>
```

```java
public class ExtentListener implements ITestListener {
    private static ExtentReports extent;
    private static final ThreadLocal<ExtentTest> TEST = new ThreadLocal<>();

    @Override
    public void onStart(ITestContext context) {
        ExtentSparkReporter spark = new ExtentSparkReporter("target/extent-report.html");
        spark.config().setReportName("Selenium Suite");
        extent = new ExtentReports();
        extent.attachReporter(spark);
    }

    @Override
    public void onTestStart(ITestResult result) {
        TEST.set(extent.createTest(result.getMethod().getMethodName()));
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        TEST.get().pass("Passed");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        TEST.get().fail(result.getThrowable());
        WebDriver driver = DriverManager.getDriver();
        if (driver != null) {
            String base64 = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BASE64);
            TEST.get().addScreenCaptureFromBase64String(base64, "Failure");
        }
    }

    @Override
    public void onFinish(ITestContext context) {
        extent.flush();                                      // writes the report file
    }
}
```

Allure is the common alternative. It uses `@Step` annotations and an AspectJ agent, and gives richer attachments and history.

---

## 51. Selenium Grid 4, cloud providers, command-line runs, CI

### 51.1 Start a Grid

```bash
# Download selenium-server-4.27.0.jar from the Selenium releases page, then:

# Standalone: hub and node in one process (simplest)
java -jar selenium-server-4.27.0.jar standalone

# Hub and node on separate processes or machines
java -jar selenium-server-4.27.0.jar hub
java -jar selenium-server-4.27.0.jar node --hub http://localhost:4444

# Grid UI: http://localhost:4444/ui
```

### 51.2 Docker Compose

```yaml
# docker-compose.yml
services:
  selenium-hub:
    image: selenium/hub:4.27.0
    ports:
      - "4444:4444"

  chrome:
    image: selenium/node-chrome:4.27.0
    shm_size: 2gb
    depends_on: [selenium-hub]
    environment:
      - SE_EVENT_BUS_HOST=selenium-hub
      - SE_EVENT_BUS_PUBLISH_PORT=4442
      - SE_EVENT_BUS_SUBSCRIBE_PORT=4443
      - SE_NODE_MAX_SESSIONS=4

  firefox:
    image: selenium/node-firefox:4.27.0
    shm_size: 2gb
    depends_on: [selenium-hub]
    environment:
      - SE_EVENT_BUS_HOST=selenium-hub
      - SE_EVENT_BUS_PUBLISH_PORT=4442
      - SE_EVENT_BUS_SUBSCRIBE_PORT=4443
```

```bash
docker compose up -d
docker compose down
```

### 51.3 Connect to Grid from the test

```java
public static WebDriver createRemoteDriver(String browser) throws MalformedURLException {
    String gridUrl = Config.get("gridUrl");                  // for example http://localhost:4444
    Capabilities caps = switch (browser.toLowerCase()) {
        case "firefox" -> new FirefoxOptions();
        case "edge"    -> new EdgeOptions();
        default        -> new ChromeOptions();
    };
    RemoteWebDriver driver = new RemoteWebDriver(URI.create(gridUrl).toURL(), caps);
    driver.setFileDetector(new LocalFileDetector());         // allows file upload from the local machine
    return driver;
}
```

### 51.4 Cloud provider (BrowserStack-style)

Read credentials from environment variables. Never commit them.

```java
String user = System.getenv("BROWSERSTACK_USERNAME");
String key  = System.getenv("BROWSERSTACK_ACCESS_KEY");

ChromeOptions options = new ChromeOptions();
options.setPlatformName("Windows 11");
options.setBrowserVersion("latest");

Map<String, Object> bstack = new HashMap<>();
bstack.put("projectName", "Selenium Workbook");
bstack.put("buildName", "build-" + System.getenv().getOrDefault("BUILD_NUMBER", "local"));
bstack.put("sessionName", "Login test");
options.setCapability("bstack:options", bstack);

WebDriver driver = new RemoteWebDriver(
    URI.create("https://" + user + ":" + key + "@hub-cloud.browserstack.com/wd/hub").toURL(),
    options);
```

The capability block name (`bstack:options`, `LT:Options`, `sauce:options`) differs per provider. Copy it from the provider's documentation.

### 51.5 Run from the command line

```bash
# Maven
mvn clean test
mvn test -Dtest=LoginTests
mvn test -Dtest=LoginTests#validLogin
mvn test -Dsurefire.suiteXmlFiles=testng.xml
mvn test -Dgroups=smoke
mvn test -Dbrowser=firefox -Dheadless=true

# Gradle
./gradlew test --tests "tests.LoginTests"
./gradlew test -Dbrowser=firefox
```

For the Maven commands to work, the `maven-surefire-plugin` needs to read the suite file and pass system properties:

```xml
<plugin>
  <groupId>org.apache.maven.plugins</groupId>
  <artifactId>maven-surefire-plugin</artifactId>
  <version>3.5.2</version>
  <configuration>
    <suiteXmlFiles>
      <suiteXmlFile>${suiteXmlFile}</suiteXmlFile>
    </suiteXmlFiles>
    <systemPropertyVariables>
      <browser>${browser}</browser>
      <headless>${headless}</headless>
    </systemPropertyVariables>
  </configuration>
</plugin>
```

with defaults in `<properties>`:

```xml
<suiteXmlFile>testng.xml</suiteXmlFile>
<browser>chrome</browser>
<headless>false</headless>
```

### 51.6 GitHub Actions

`.github/workflows/selenium.yml`:

```yaml
name: Selenium tests
on:
  push:
    branches: [main]
  pull_request:

jobs:
  test:
    runs-on: ubuntu-latest
    steps:
      - uses: actions/checkout@v4

      - uses: actions/setup-java@v4
        with:
          distribution: temurin
          java-version: 17
          cache: maven

      - name: Run tests (headless Chrome)
        run: mvn -B clean test -Dheadless=true

      - name: Upload reports
        if: always()
        uses: actions/upload-artifact@v4
        with:
          name: test-reports
          path: |
            target/surefire-reports
            target/screenshots
            target/extent-report.html
```

GitHub-hosted Ubuntu runners include Chrome, and Selenium Manager picks the matching driver.

---

## 52. Utility patterns

### 52.1 Find broken links

```java
HttpClient client = HttpClient.newBuilder()
    .followRedirects(HttpClient.Redirect.NORMAL)
    .connectTimeout(Duration.ofSeconds(5))
    .build();

driver.get("https://the-internet.herokuapp.com/broken_images");   // or any page with links

List<String> broken = new ArrayList<>();
for (WebElement link : driver.findElements(By.cssSelector("a[href]"))) {
    String url = link.getAttribute("href");
    if (url == null || !url.startsWith("http")) continue;
    try {
        HttpRequest request = HttpRequest.newBuilder(URI.create(url))
            .method("HEAD", HttpRequest.BodyPublishers.noBody())
            .timeout(Duration.ofSeconds(10))
            .build();
        int status = client.send(request, HttpResponse.BodyHandlers.discarding()).statusCode();
        if (status >= 400) broken.add(url + " -> " + status);
    } catch (Exception e) {
        broken.add(url + " -> " + e.getClass().getSimpleName());
    }
}
Assert.assertTrue(broken.isEmpty(), "Broken links: " + broken);
```

### 52.2 Broken images

```java
JavascriptExecutor js = (JavascriptExecutor) driver;
for (WebElement img : driver.findElements(By.tagName("img"))) {
    Boolean loaded = (Boolean) js.executeScript(
        "return arguments[0].complete && arguments[0].naturalWidth > 0;", img);
    if (!loaded) System.out.println("Broken image: " + img.getAttribute("src"));
}
```

### 52.3 Auto-suggest (Pattern)

```java
driver.findElement(By.id("search")).sendKeys("sele");
List<WebElement> suggestions = wait.until(
    ExpectedConditions.visibilityOfAllElementsLocatedBy(By.cssSelector("ul.suggestions li")));

suggestions.stream()
    .filter(s -> s.getText().equalsIgnoreCase("selenium"))
    .findFirst()
    .orElseThrow(() -> new NoSuchElementException("Suggestion not found"))
    .click();
```

### 52.4 Date picker (Pattern)

```java
// Preferred: type the date if the field accepts text
WebElement date = driver.findElement(By.id("dob"));
date.clear();
date.sendKeys("15/08/1995");

// Calendar widget: navigate to the month, then click the day
driver.findElement(By.id("dob")).click();
while (!driver.findElement(By.cssSelector(".month-title")).getText().equals("August 1995")) {
    driver.findElement(By.cssSelector("button.prev")).click();
}
driver.findElement(By.xpath("//td[not(contains(@class,'disabled'))][normalize-space()='15']")).click();
```

The first approach is faster and less fragile. Use the calendar clicks only to test the widget.

### 52.5 Retry a block of steps until it passes

```java
public static <T> T retry(int attempts, Duration pause, Supplier<T> action) {
    RuntimeException last = null;
    for (int i = 1; i <= attempts; i++) {
        try {
            return action.get();
        } catch (RuntimeException e) {
            last = e;
            try { Thread.sleep(pause.toMillis()); } catch (InterruptedException ie) {
                Thread.currentThread().interrupt();
                throw new IllegalStateException(ie);
            }
        }
    }
    throw last;
}
```

Use this only for steps that depend on external timing, such as a background job or an email arriving. For page elements, use a wait.

---

## Practice checklist (additions)

- [ ] Resize, position, minimise and fullscreen the window.
- [ ] Find an element with a relative locator and with `ByChained`.
- [ ] Read content from a Shadow DOM.
- [ ] List all options of a dropdown and check one with `getAllSelectedOptions()`.
- [ ] Move a slider with the keyboard and with `clickAndHold` plus `moveByOffset`.
- [ ] Scroll with `scrollToElement` and `scrollFromOrigin`.
- [ ] Switch through nested frames with `parentFrame()` and `defaultContent()`.
- [ ] Open a new tab with `newWindow(WindowType.TAB)`.
- [ ] Wait for a window count with `numberOfWindowsToBe(2)`.
- [ ] Log in through Basic Auth.
- [ ] Run each ExpectedCondition from section 37.1.
- [ ] Use `stalenessOf` on the Dynamic Controls page.
- [ ] Load more items on Infinite Scroll.
- [ ] Trigger each exception in section 39 on purpose and fix it.
- [ ] Run an async script and read local storage.
- [ ] Download a file and verify its size.
- [ ] Check that a table column is sorted.
- [ ] Take an element screenshot and a failure screenshot from a listener.
- [ ] Run the same test on Chrome, Firefox and Edge from a browser factory.
- [ ] Block a URL or set a geolocation with a CDP command.
- [ ] Refactor a test to use `BasePage`.
- [ ] Use groups to run only the smoke tests.
- [ ] Use `SoftAssert` and call `assertAll()`.
- [ ] Add a listener that saves a screenshot on failure.
- [ ] Run four tests in parallel with a `ThreadLocal` driver.
- [ ] Start a Grid with Docker Compose and run a test against it.
- [ ] Run the suite from the command line and in a CI workflow.

---

## 53. Challenging DOM

The page at `/challenging_dom` has a table with dynamically regenerated IDs on every load and styled buttons whose class names change. The challenge is to interact without relying on those brittle values.

```java
driver.get("https://the-internet.herokuapp.com/challenging_dom");

// Click a styled button without relying on its class (which changes each load)
driver.findElement(By.cssSelector(".button")).click();

// Find a row in the table by its first-column text, then click its edit link
WebElement table = driver.findElement(By.cssSelector("table"));
WebElement editLink = table.findElement(
    By.xpath(".//tr[td[1][normalize-space()='Iuvaret0']]/td[last()]/a[text()='edit']"));
editLink.click();

// Delete link in the same row
WebElement deleteLink = table.findElement(
    By.xpath(".//tr[td[1][normalize-space()='Iuvaret0']]/td[last()]/a[text()='delete']"));
System.out.println("Delete href: " + deleteLink.getAttribute("href"));

// Read every row into a list of maps (same pattern as §42.2)
List<WebElement> headers = driver.findElements(By.cssSelector("thead th"));
List<String> headerText = headers.stream().map(WebElement::getText).toList();

for (WebElement row : driver.findElements(By.cssSelector("tbody tr"))) {
    List<WebElement> cells = row.findElements(By.tagName("td"));
    for (int i = 0; i < headerText.size(); i++) {
        System.out.print(headerText.get(i) + ": " + cells.get(i).getText() + "  ");
    }
    System.out.println();
}
```

The canvas element and the button IDs are regenerated on every page load. Use text content, structural XPath or CSS attribute selectors rather than auto-generated IDs.

---

## 54. Disappearing Elements

`/disappearing_elements` renders a navigation bar whose item count changes on every load. One optional item appears or disappears at random.

```java
driver.get("https://the-internet.herokuapp.com/disappearing_elements");

// findElements never throws — it returns an empty list when nothing matches
List<WebElement> menuItems = driver.findElements(By.cssSelector("ul li a"));
System.out.println("Menu items this load: " + menuItems.size());

boolean galleryPresent = menuItems.stream()
    .anyMatch(e -> e.getText().equalsIgnoreCase("Gallery"));
System.out.println("Gallery present: " + galleryPresent);

// If you need the optional item to be present, refresh until it appears
Wait<WebDriver> fluentWait = new FluentWait<>(driver)
    .withTimeout(Duration.ofSeconds(15))
    .pollingEvery(Duration.ofMillis(500));

fluentWait.until(d -> {
    d.navigate().refresh();
    return d.findElements(By.cssSelector("ul li a")).stream()
        .anyMatch(e -> e.getText().equalsIgnoreCase("Gallery"));
});

System.out.println("Gallery appeared after refresh");
```

Use `findElements` (not `findElement`) any time an element may legitimately be absent. Never rely on a fixed element count for pages that randomly vary their content.

---

## 55. Add/Remove Elements

`/add_remove_elements/` lets you add Delete buttons dynamically and then remove them. It is the canonical exercise for counting and iterating over dynamically added elements.

```java
driver.get("https://the-internet.herokuapp.com/add_remove_elements/");

WebElement addButton = driver.findElement(By.xpath("//button[text()='Add Element']"));

// Add three Delete buttons
for (int i = 0; i < 3; i++) {
    addButton.click();
}

List<WebElement> deleteButtons = driver.findElements(
    By.cssSelector("button.added-manually"));
Assert.assertEquals(deleteButtons.size(), 3,
    "Three Delete buttons should be present");

// Remove all added elements
// Collect to a new list first because the DOM changes on each click
for (WebElement btn : new ArrayList<>(deleteButtons)) {
    btn.click();
}

Assert.assertEquals(
    driver.findElements(By.cssSelector("button.added-manually")).size(), 0,
    "All Delete buttons should be removed");
```

After removing one element, the remaining WebElement references in the original list become stale. Collect the list into a snapshot (`new ArrayList<>`) or re-query after each removal.

---

## 56. A/B Testing

`/abtest` randomly serves one of two page variants. The goal is to detect which variant loaded rather than to assert a fixed value.

```java
driver.get("https://the-internet.herokuapp.com/abtest");

String heading = driver.findElement(By.tagName("h3")).getText();
// Heading is either "A/B Test Variation 1" or "A/B Test Control"
System.out.println("Variant served: " + heading);

Assert.assertTrue(
    heading.startsWith("A/B Test"),
    "Expected an A/B Test heading, got: " + heading);

String body = driver.findElement(By.tagName("p")).getText();
Assert.assertFalse(body.isBlank(), "Description paragraph should not be empty");

// If the test must run on a specific variant, force it via a cookie before navigating
driver.manage().addCookie(new Cookie("optimizelyEndUserId", "oeu_control"));
driver.navigate().refresh();
System.out.println("Heading after forcing variant: " +
    driver.findElement(By.tagName("h3")).getText());
```

Do not assert the exact heading text if the test covers both variants. Assert on the common prefix or on elements that are always present regardless of variant.

---

## 57. Notification Messages

`/notification_message_rendered` shows a flash notification each time you click the link. The message text is not deterministic — it may read "Action successful" or "Action unsuccessful".

```java
driver.get("https://the-internet.herokuapp.com/notification_message_rendered");

// Click the link to trigger a flash notification
driver.findElement(By.linkText("Click here")).click();

WebElement flash = wait.until(
    ExpectedConditions.visibilityOfElementLocated(By.id("flash")));
String message = flash.getText();
System.out.println("Notification: " + message);

// The message text is non-deterministic; assert on what is always present
Assert.assertTrue(message.toLowerCase().contains("action"),
    "Flash notification should mention 'action'");

// Verify the flash container disappears after clicking its close button
flash.findElement(By.cssSelector("a.close")).click();
wait.until(ExpectedConditions.invisibilityOf(flash));
```

---

## 58. Digest Authentication

HTTP Digest Auth is a challenge-response scheme. Embedding credentials in the URL does not work for Digest (unlike Basic Auth). Use Selenium 4's `HasAuthentication` interface, which handles both Basic and Digest at the browser level.

```java
// HasAuthentication applies to ChromeDriver and FirefoxDriver
((HasAuthentication) driver).register(
    uri -> uri.getHost().equals("the-internet.herokuapp.com"),
    UsernameAndPassword.of("admin", "admin"));

driver.get("https://the-internet.herokuapp.com/digest_auth");

String bodyText = driver.findElement(By.tagName("p")).getText();
Assert.assertTrue(bodyText.contains("Congratulations"),
    "Expected success message after Digest Auth");
```

For `RemoteWebDriver` (Grid or cloud), augment the driver before registering:

```java
driver = new Augmenter().augment(driver);
((HasAuthentication) driver).register(UsernameAndPassword.of("admin", "admin"));
```

---

## 59. Exit Intent

The exit intent overlay fires when the mouse leaves the viewport. Browser automation does not natively move the pointer outside the browser window, so dispatch a synthetic `mouseout` event from JavaScript.

```java
driver.get("https://the-internet.herokuapp.com/exit_intent");

// Dispatch a mouseout event that simulates the pointer leaving the viewport
((JavascriptExecutor) driver).executeScript("""
    document.dispatchEvent(new MouseEvent('mouseleave', {
        bubbles: true, clientX: 0, clientY: -1
    }));
    """);

WebElement modal = wait.until(
    ExpectedConditions.visibilityOfElementLocated(By.id("ouibounce-modal")));
Assert.assertTrue(modal.isDisplayed(), "Exit intent modal should appear");

// Close the modal
modal.findElement(By.cssSelector(".modal-footer p")).click();
wait.until(ExpectedConditions.invisibilityOf(modal));
System.out.println("Modal dismissed");
```

The overlay uses the `ouibounce` library. If the event name or selector changes, inspect the page source to find the trigger event and modal ID.

---

## 60. Forgot Password

`/forgot_password` is a simple single-field form. It tests navigation after a form submission and reading a confirmation heading.

```java
driver.get("https://the-internet.herokuapp.com/forgot_password");

WebElement emailField = driver.findElement(By.id("email"));
emailField.sendKeys("test@example.com");
driver.findElement(By.id("form_submit")).click();

// The page navigates to a confirmation view
WebElement confirmation = wait.until(
    ExpectedConditions.visibilityOfElementLocated(By.tagName("h1")));
System.out.println("Confirmation: " + confirmation.getText());

// Verify the URL changed to the confirmation page
Assert.assertTrue(driver.getCurrentUrl().contains("email_sent"),
    "Should navigate to the email-sent confirmation page");
```

---

## 61. Form Validation

HTML5 native validation messages are shown by the browser and cannot be read with `getText()`. Use `checkValidity()` and `validationMessage` via JavaScriptExecutor.

```java
driver.get("https://the-internet.herokuapp.com/login");

// Submit with empty fields to trigger native validation
driver.findElement(By.cssSelector("button.radius")).click();

WebElement username = driver.findElement(By.id("username"));
JavascriptExecutor js = (JavascriptExecutor) driver;

// checkValidity() returns false when the field fails constraint validation
boolean isValid = (Boolean) js.executeScript("return arguments[0].checkValidity();", username);
Assert.assertFalse(isValid, "Empty required field should be invalid");

String validationMsg = (String) js.executeScript(
    "return arguments[0].validationMessage;", username);
System.out.println("Validation message: " + validationMsg);

// Verify required attribute
Assert.assertEquals(username.getDomAttribute("type"), "text");

// Fill in the username; now only password should be invalid
username.sendKeys("tomsmith");
driver.findElement(By.cssSelector("button.radius")).click();

WebElement password = driver.findElement(By.id("password"));
boolean passValid = (Boolean) js.executeScript("return arguments[0].checkValidity();", password);
Assert.assertFalse(passValid, "Empty password field should be invalid");
```

---

## 62. JavaScript onload event error

`/javascript_error` deliberately throws a JavaScript error on page load. Capture it with the CDP Log domain.

```java
ChromeDriver driver = new ChromeDriver();
DevTools devTools = driver.getDevTools();
devTools.createSession();

List<String> jsErrors = new CopyOnWriteArrayList<>();

devTools.send(Log.enable());
devTools.addListener(Log.entryAdded(), entry -> {
    if ("error".equalsIgnoreCase(entry.getLevel().toString())) {
        jsErrors.add(entry.getText());
    }
});

driver.get("https://the-internet.herokuapp.com/javascript_error");
Thread.sleep(1000);     // let the onload error fire

System.out.println("JS errors: " + jsErrors.size());
jsErrors.forEach(System.out::println);

Assert.assertFalse(jsErrors.isEmpty(),
    "Page should produce at least one JavaScript error on load");

driver.quit();
```

Alternatively, capture errors with the Network domain or poll `window.onerror` via `executeScript`. The CDP listener is more reliable because it catches errors before your script runs.

---

## 63. jQuery UI Menus

`/jqueryui/menu` renders a multi-level keyboard-navigable menu built with jQuery UI. Hover over each level to reveal the next.

```java
driver.get("https://the-internet.herokuapp.com/jqueryui/menu");

Actions actions = new Actions(driver);

// Hover the top-level "Enabled" item to open the sub-menu
WebElement enabled = driver.findElement(By.id("ui-id-3"));
actions.moveToElement(enabled).perform();

// Hover "Downloads" to reveal its child items
WebElement downloads = wait.until(
    ExpectedConditions.visibilityOfElementLocated(By.id("ui-id-4")));
actions.moveToElement(downloads).perform();

// Click the "PDF" leaf item
WebElement pdf = wait.until(
    ExpectedConditions.elementToBeClickable(By.id("ui-id-6")));
pdf.click();

// The site navigates to a PDF download page
wait.until(ExpectedConditions.urlContains("pdf"));
System.out.println("After menu click: " + driver.getCurrentUrl());

// Navigate "Disabled" items — confirm they are not clickable
driver.navigate().back();
WebElement disabled = driver.findElement(By.cssSelector(".ui-state-disabled"));
Assert.assertFalse(disabled.isEnabled(), "Disabled menu item should not be enabled");
```

---

## 64. Accessibility Issues

`/accessibility` demonstrates common accessibility defects (missing labels, low contrast, absent alt text). Use Selenium 4's built-in accessibility APIs to detect some of these in code.

```java
driver.get("https://the-internet.herokuapp.com/login");

// Built-in ARIA getters
WebElement loginBtn = driver.findElement(By.cssSelector("button.radius"));
System.out.println("Role: "            + loginBtn.getAriaRole());
System.out.println("Accessible name: " + loginBtn.getAccessibleName());

// Check all images have a non-empty alt attribute
List<WebElement> images = driver.findElements(By.tagName("img"));
List<String> missingAlt = images.stream()
    .filter(img -> {
        String alt = img.getDomAttribute("alt");
        return alt == null || alt.isBlank();
    })
    .map(img -> img.getAttribute("src"))
    .toList();
Assert.assertTrue(missingAlt.isEmpty(),
    "Images missing alt text: " + missingAlt);

// Check every visible text input has an associated <label>
List<WebElement> inputs = driver.findElements(
    By.cssSelector("input:not([type='hidden']):not([type='submit'])"));
for (WebElement input : inputs) {
    String id = input.getDomAttribute("id");
    if (id != null && !id.isBlank()) {
        List<WebElement> labels = driver.findElements(
            By.cssSelector("label[for='" + id + "']"));
        Assert.assertFalse(labels.isEmpty(),
            "Input id='" + id + "' has no associated <label>");
    }
}

// Check colour contrast ratio via getComputedStyle (a rough check)
Map<?, ?> style = (Map<?, ?>) ((JavascriptExecutor) driver).executeScript("""
    const s = window.getComputedStyle(arguments[0]);
    return {color: s.color, background: s.backgroundColor};
    """, loginBtn);
System.out.println("Button colour / background: " + style);
```

Full accessibility audits require dedicated tools (axe-core, Lighthouse) and manual testing with screen readers. Selenium checks are complementary, not a replacement.

---

## 65. Browser Permissions

Grant or deny browser permissions (geolocation, notifications, clipboard) before the page requests them, using the CDP Browser domain.

```java
ChromeDriver driver = new ChromeDriver();
DevTools devTools = driver.getDevTools();
devTools.createSession();

// Grant geolocation permission for the target origin
devTools.send(Browser.grantPermissions(
    List.of(PermissionType.GEOLOCATION),
    Optional.empty(),
    Optional.of("https://the-internet.herokuapp.com")));

driver.get("https://the-internet.herokuapp.com/geolocation");
driver.findElement(By.cssSelector("#content button")).click();

WebElement result = wait.until(
    ExpectedConditions.visibilityOfElementLocated(By.id("demo")));
System.out.println("Geolocation result: " + result.getText());

// Deny notification permission
devTools.send(Browser.grantPermissions(
    List.of(PermissionType.NOTIFICATIONS),
    Optional.empty(),
    Optional.of("https://the-internet.herokuapp.com")));
// Setting to DENIED is done via setPermission with DENIED state:
devTools.send(Browser.setPermission(
    new PermissionDescriptor("notifications", Optional.empty(), Optional.empty(),
                             Optional.empty(), Optional.empty()),
    PermissionSetting.DENIED,
    Optional.empty(),
    Optional.empty()));

// Reset all permissions after the test
devTools.send(Browser.resetPermissions(Optional.empty()));
driver.quit();
```

---

## 66. Canvas

Selenium cannot read pixel data from a `<canvas>` directly. Interact with it via Actions (mouse gestures) and read state via JavaScript.

```java
driver.get("https://the-internet.herokuapp.com/canvas");

WebElement canvas = driver.findElement(By.id("canvas"));
int w = canvas.getSize().getWidth();
int h = canvas.getSize().getHeight();

// Draw a diagonal line across the canvas
new Actions(driver)
    .moveToElement(canvas, -w / 4, -h / 4)
    .clickAndHold()
    .moveByOffset(w / 2, h / 2)
    .release()
    .perform();

// Read the pixel colour at the centre point
String pixel = (String) ((JavascriptExecutor) driver).executeScript("""
    const c = arguments[0];
    const d = c.getContext('2d')
               .getImageData(c.width / 2, c.height / 2, 1, 1).data;
    return 'rgba(' + d[0] + ',' + d[1] + ',' + d[2] + ',' + d[3] + ')';
    """, canvas);
System.out.println("Pixel at centre: " + pixel);

// Export the canvas as a PNG for visual comparison
String dataUrl = (String) ((JavascriptExecutor) driver)
    .executeScript("return arguments[0].toDataURL('image/png');", canvas);
byte[] png = Base64.getDecoder().decode(dataUrl.split(",")[1]);
Files.createDirectories(Path.of("target"));
Files.write(Path.of("target", "canvas.png"), png);
```

---

## 67. SVG

SVG elements live in the same DOM as HTML and can be located with CSS or XPath. `click()` works on SVG shapes; use Actions when the element is small or needs precise positioning.

```java
driver.get("https://the-internet.herokuapp.com/svg");

// Locate an SVG circle by its cx attribute
WebElement circle = driver.findElement(By.cssSelector("circle"));
System.out.println("Fill: " + circle.getCssValue("fill"));
System.out.println("cx: "   + circle.getDomAttribute("cx"));

// Click via Actions (more reliable for small SVG targets)
new Actions(driver).click(circle).perform();

// Read the SVG's title element
String title = driver.findElement(By.cssSelector("svg title")).getText();
System.out.println("SVG title: " + title);

// Get bounding box via JavaScript
Map<?, ?> bbox = (Map<?, ?>) ((JavascriptExecutor) driver).executeScript("""
    const r = arguments[0].getBoundingClientRect();
    return {x: r.x, y: r.y, width: r.width, height: r.height};
    """, circle);
System.out.println("Bounding box: " + bbox);

// Find all SVG path elements and count them
int pathCount = driver.findElements(By.cssSelector("svg path")).size();
System.out.println("SVG path elements: " + pathCount);
```

XPath works for SVG elements in most browsers. For namespaced SVG attributes (e.g. `xlink:href`) prefer `getDomAttribute` over `getAttribute`.

---

## 68. Native Dialog

The browser's native OS file-chooser cannot be driven by WebDriver. The standard workaround is to send the file path directly to the `<input type="file">` element, bypassing the dialog entirely.

```java
driver.get("https://the-internet.herokuapp.com/upload");

WebElement fileInput = driver.findElement(By.id("file-upload"));

// If the input is hidden, make it interactable first
((JavascriptExecutor) driver).executeScript(
    "arguments[0].style.display = 'block'; " +
    "arguments[0].style.visibility = 'visible';", fileInput);

Path tempFile = Files.createTempFile("native-dialog-test", ".txt");
Files.writeString(tempFile, "native dialog workaround");
fileInput.sendKeys(tempFile.toAbsolutePath().toString());

driver.findElement(By.id("file-submit")).click();

WebElement uploaded = wait.until(
    ExpectedConditions.visibilityOfElementLocated(By.id("uploaded-files")));
Assert.assertTrue(uploaded.getText().contains(tempFile.getFileName().toString()),
    "Uploaded file name should appear on the page");

Files.deleteIfExists(tempFile);
```

For `window.confirm`, `window.alert` and `window.prompt` dialogs use `driver.switchTo().alert()` (§10). For print dialogs, suppress them with `window.print = function(){};` via JavaScriptExecutor before the trigger.

---

## 69. Toasts

Toast notifications appear briefly and auto-dismiss. Wait for them to become visible, read their text, then optionally wait for them to disappear.

```java
driver.get("https://the-internet.herokuapp.com/toasts");

// Trigger each toast type
String[] types = {"success", "info", "warning", "error"};

for (String type : types) {
    driver.findElement(
        By.cssSelector("button[data-toast-type='" + type + "']")).click();

    WebElement toast = wait.until(
        ExpectedConditions.visibilityOfElementLocated(
            By.cssSelector(".toast.toast--" + type)));

    System.out.println(type.toUpperCase() + ": " + toast.getText());

    // Wait for auto-dismiss before triggering the next toast
    wait.until(ExpectedConditions.invisibilityOf(toast));
}

// If the page has a single generic trigger, read the toast text regardless of type
driver.findElement(By.cssSelector("button.toast-trigger")).click();
WebElement anyToast = wait.until(
    ExpectedConditions.visibilityOfElementLocated(By.cssSelector("[role='status']")));
Assert.assertFalse(anyToast.getText().isBlank(), "Toast should contain text");
```

If the toast appears and disappears faster than your polling interval, reduce it: `.pollingEvery(Duration.ofMillis(100))`.

---

## 70. Pointer Events

Modern browsers fire `PointerEvent` in addition to `MouseEvent`. Selenium's Actions API emits pointer events automatically in Selenium 4. You can also dispatch them via JavaScript for edge cases.

```java
driver.get("https://the-internet.herokuapp.com/pointer_events");

WebElement target = driver.findElement(By.id("pointer-events-test"));

// Actions synthesises pointerdown / pointerup / click
new Actions(driver)
    .moveToElement(target)
    .click()
    .perform();

WebElement result = wait.until(
    ExpectedConditions.visibilityOfElementLocated(By.id("result")));
System.out.println("After click: " + result.getText());

// Dispatch a raw PointerEvent from JavaScript for non-standard event types
((JavascriptExecutor) driver).executeScript("""
    arguments[0].dispatchEvent(
        new PointerEvent('pointerenter', {bubbles: true, pointerId: 1, pointerType: 'mouse'})
    );
    """, target);

// Touch simulation via pointerType = 'touch'
((JavascriptExecutor) driver).executeScript("""
    arguments[0].dispatchEvent(
        new PointerEvent('pointerdown', {
            bubbles: true, pointerId: 2, pointerType: 'touch',
            clientX: 100, clientY: 200
        })
    );
    """, target);
```

---

## 71. Read-only Inputs

Read-only fields have the `readonly` DOM attribute. They accept focus and selection but reject keyboard input from both the user and WebDriver.

```java
driver.get("https://the-internet.herokuapp.com/read_only_inputs");

List<WebElement> inputs = driver.findElements(By.cssSelector("input[type='text']"));

for (WebElement input : inputs) {
    boolean isReadOnly = input.getDomAttribute("readonly") != null;
    String value = input.getDomProperty("value");
    System.out.println("Value: '" + value + "' | readOnly: " + isReadOnly);

    if (isReadOnly) {
        String before = input.getDomProperty("value");
        try { input.sendKeys("override attempt"); } catch (Exception ignored) { }
        // Value must remain unchanged
        Assert.assertEquals(input.getDomProperty("value"), before,
            "Read-only field value must not change");

        // Confirm the DOM property is true
        Assert.assertTrue((Boolean) ((JavascriptExecutor) driver)
            .executeScript("return arguments[0].readOnly;", input));
    }
}
```

`readonly` inputs are still submitted with the form and are not the same as `disabled` inputs. A `disabled` input is excluded from form submission and fails `isEnabled()`.

---

## 72. Responsive Layout

Resize the viewport to common breakpoints and assert on layout changes (visible/hidden elements, stacked columns, hamburger menu).

```java
record Viewport(String label, int width, int height) {}

List<Viewport> viewports = List.of(
    new Viewport("mobile",  375,  812),
    new Viewport("tablet",  768, 1024),
    new Viewport("desktop", 1920, 1080)
);

for (Viewport vp : viewports) {
    driver.manage().window().setSize(new Dimension(vp.width(), vp.height()));
    driver.navigate().refresh();

    // Allow the layout to repaint
    Thread.sleep(300);

    boolean navVisible = driver.findElements(By.cssSelector("nav a, header a"))
        .stream().anyMatch(WebElement::isDisplayed);
    System.out.printf("%s (%dpx): nav links visible = %b%n",
        vp.label(), vp.width(), navVisible);

    // Take a screenshot at each viewport for visual review
    ScreenshotUtil.takeScreenshot(driver, "responsive_" + vp.label());
}

// Always restore a standard size afterwards
driver.manage().window().setSize(new Dimension(1920, 1080));
```

Responsive layout testing verifies element visibility and stacking. For pixel-perfect visual comparison use a visual testing tool on top of the screenshots.

---

## 73. Shifting Content

`/shifting_content` serves pages where elements shift position on each load. The goal is to detect the shift rather than assert a fixed location.

```java
// Menu shift
driver.get("https://the-internet.herokuapp.com/shifting_content/menu");

List<Integer> xPositions = new ArrayList<>();
for (int i = 0; i < 3; i++) {
    WebElement menu = driver.findElement(By.cssSelector("ul"));
    xPositions.add(menu.getLocation().getX());
    if (i < 2) driver.navigate().refresh();
}
System.out.println("Menu x across reloads: " + xPositions);
boolean shifted = xPositions.stream().distinct().count() > 1;
System.out.println("Menu shifted: " + shifted);

// Image shift
driver.get("https://the-internet.herokuapp.com/shifting_content/image");
WebElement img = driver.findElement(By.cssSelector("#content img"));
int naturalW = ((Long) ((JavascriptExecutor) driver)
    .executeScript("return arguments[0].naturalWidth;", img)).intValue();
System.out.println("Natural width: " + naturalW + "px");

// List shift
driver.get("https://the-internet.herokuapp.com/shifting_content/list");
List<String> items = driver.findElements(By.cssSelector("ul li"))
    .stream().map(WebElement::getText).toList();
System.out.println("List items: " + items);
```

---

## 74. Slow Resources and Slow & Failing API

Use page-load strategy `EAGER` so the test does not block on slow third-party scripts. Monitor network failures with the CDP Network domain.

```java
// 74.1 EAGER strategy — returns after DOMContentLoaded, not after all resources
ChromeOptions opts = new ChromeOptions();
opts.setPageLoadStrategy(PageLoadStrategy.EAGER);
WebDriver eagerDriver = new ChromeDriver(opts);
eagerDriver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(60));

try {
    eagerDriver.get("https://the-internet.herokuapp.com/slow_external_javascript");
    // DOM is ready; slow external scripts may still load in the background
    new WebDriverWait(eagerDriver, Duration.ofSeconds(30)).until(d ->
        "complete".equals(((JavascriptExecutor) d)
            .executeScript("return document.readyState")));
    System.out.println("Page fully loaded");
} finally {
    eagerDriver.quit();
}

// 74.2 Detect network failures with CDP
ChromeDriver cdpDriver = new ChromeDriver();
DevTools devTools = cdpDriver.getDevTools();
devTools.createSession();
devTools.send(Network.enable(Optional.empty(), Optional.empty(), Optional.empty()));

List<String> failedRequests = new CopyOnWriteArrayList<>();
devTools.addListener(Network.loadingFailed(),
    event -> failedRequests.add(event.getRequestId() + " " + event.getErrorText()));

cdpDriver.get("https://the-internet.herokuapp.com/");
Thread.sleep(2000);

System.out.println("Failed network requests: " + failedRequests.size());
failedRequests.forEach(System.out::println);
cdpDriver.quit();
```

---

## 75. SPA Routing

Single-page applications change the URL hash or history state without a full page reload. Wait for the route change rather than for a new page load.

```java
driver.get("https://the-internet.herokuapp.com/spa");

// Wait for the SPA shell to mount
wait.until(ExpectedConditions.presenceOfElementLocated(
    By.cssSelector("#root, #app, main, [data-reactroot]")));

// Collect all in-page navigation links
List<WebElement> navLinks = driver.findElements(
    By.cssSelector("nav a, [role='navigation'] a"));
System.out.println("SPA nav links: " +
    navLinks.stream().map(e -> e.getText() + " -> " + e.getAttribute("href")).toList());

if (!navLinks.isEmpty()) {
    String prevUrl = driver.getCurrentUrl();

    navLinks.get(0).click();

    // Wait for the URL to change (hash or path update)
    wait.until(d -> !d.getCurrentUrl().equals(prevUrl));
    System.out.println("Routed to: " + driver.getCurrentUrl());

    // Wait for the new view to render
    wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector("h1, h2, main")));

    // Browser back/forward works in SPAs that use the History API
    driver.navigate().back();
    wait.until(ExpectedConditions.urlToBe(prevUrl));
    System.out.println("Back to: " + driver.getCurrentUrl());
}
```

---

## 76. Subdirectories

The site exposes status-code pages under `/status_codes/`. Selenium follows redirects automatically; you cannot read the HTTP status of a navigation without CDP or an external HTTP client.

```java
// Navigate to individual status-code pages
int[] codes = {200, 301, 404, 500};
for (int code : codes) {
    driver.get("https://the-internet.herokuapp.com/status_codes/" + code);

    // Selenium follows the 301 redirect; assert on the final URL
    System.out.println(code + " -> final URL: " + driver.getCurrentUrl());

    String body = driver.findElement(By.tagName("p")).getText();
    Assert.assertTrue(body.contains(String.valueOf(code)),
        "Page body should mention the status code");
}

// Read the HTTP status code without the browser using HttpClient (Java 11+)
HttpClient client = HttpClient.newBuilder()
    .followRedirects(HttpClient.Redirect.NEVER)
    .build();

for (int code : new int[]{200, 301, 404, 500}) {
    HttpRequest req = HttpRequest.newBuilder(
        URI.create("https://the-internet.herokuapp.com/status_codes/" + code))
        .GET().build();
    int status = client.send(req, HttpResponse.BodyHandlers.discarding()).statusCode();
    Assert.assertEquals(status, code,
        "HTTP status for /" + code + " should be " + code);
}
```

---

## 77. Secure File Download

`/secure_file_download` requires authentication before the file link is accessible. Register credentials with `HasAuthentication` before navigating, then download as in §41.1.

```java
Path downloadDir = Files.createTempDirectory("secure-dl");

Map<String, Object> prefs = new HashMap<>();
prefs.put("download.default_directory", downloadDir.toAbsolutePath().toString());
prefs.put("download.prompt_for_download", false);

ChromeOptions options = new ChromeOptions();
options.setExperimentalOption("prefs", prefs);
ChromeDriver driver = new ChromeDriver(options);

((HasAuthentication) driver).register(UsernameAndPassword.of("admin", "admin"));
driver.get("https://the-internet.herokuapp.com/secure_file_download");

WebElement link = wait.until(
    ExpectedConditions.elementToBeClickable(By.cssSelector(".example a")));
String fileName = link.getText().trim();
link.click();

new WebDriverWait(driver, Duration.ofSeconds(20)).until(d -> {
    Path file = downloadDir.resolve(fileName);
    try {
        return Files.exists(file) && Files.size(file) > 0
            && !Files.exists(downloadDir.resolve(fileName + ".crdownload"));
    } catch (IOException e) { return false; }
});

Assert.assertTrue(Files.size(downloadDir.resolve(fileName)) > 0,
    "Downloaded file should be non-empty");
driver.quit();
```

---

## 78. Modern File Download

The modern file download page may use the HTML `download` attribute, the Fetch API, or Blob URLs rather than a plain anchor. The browser-side download mechanism is the same; the CDP interception approach lets you capture the response body without waiting for disk I/O.

```java
ChromeDriver driver = new ChromeDriver();
DevTools devTools = driver.getDevTools();
devTools.createSession();
devTools.send(Network.enable(Optional.empty(), Optional.empty(), Optional.empty()));

Map<Network.RequestId, String> responseUrls = new ConcurrentHashMap<>();
devTools.addListener(Network.responseReceived(), event ->
    responseUrls.put(event.getRequestId(), event.getResponse().getUrl()));

driver.get("https://the-internet.herokuapp.com/download");
driver.findElement(By.cssSelector(".example a")).click();

Thread.sleep(1500);  // let the network response complete

responseUrls.forEach((id, url) -> {
    if (url.contains("/download/")) {
        try {
            String body = devTools.send(Network.getResponseBody(id)).getBody();
            System.out.println("Intercepted: " + url + " (" + body.length() + " bytes)");
        } catch (Exception e) {
            System.out.println("Body not available for: " + url);
        }
    }
});
driver.quit();
```

For Blob URL downloads (where `URL.createObjectURL` is used), the response body is not available through the network interception layer. Verify those via the filesystem as in §41.1.

---

## 79. Advanced Iframes

`/iframe` embeds a TinyMCE rich-text editor in an iframe. The editor body is a `contenteditable` element, not a standard input.

```java
driver.get("https://the-internet.herokuapp.com/iframe");

// Wait until the frame is ready, then switch
wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(
    By.id("mce_0_ifr")));

WebElement body = wait.until(
    ExpectedConditions.presenceOfElementLocated(By.id("tinymce")));

// Select all and replace
body.sendKeys(Keys.chord(Keys.CONTROL, "a"));
body.sendKeys("Advanced iframe automation with Selenium 4");

// Read the content via innerText (not getText, which may return empty for contenteditable)
String innerText = (String) ((JavascriptExecutor) driver)
    .executeScript("return arguments[0].innerText;", body);
System.out.println("Editor content: " + innerText);
Assert.assertTrue(innerText.contains("Advanced iframe automation"));

// Return to the main document and verify the toolbar is there
driver.switchTo().defaultContent();

WebElement toolbar = driver.findElement(By.cssSelector(".tox-toolbar__primary, .mce-toolbar"));
Assert.assertTrue(toolbar.isDisplayed(), "TinyMCE toolbar is in the main document");

// parentFrame() usage — navigate to an iframe inside another iframe
// driver.switchTo().frame("outer");
// driver.switchTo().frame("inner");     // now inside outer > inner
// driver.switchTo().parentFrame();      // back to outer
// driver.switchTo().defaultContent();   // back to top
```

---

## 80. Advanced Shadow DOM

`/shadowdom` exposes multiple `<my-paragraph>` custom elements, each with its own shadow root. Nested shadow hosts require chaining `getShadowRoot()` calls.

```java
driver.get("https://the-internet.herokuapp.com/shadowdom");

// First shadow host
WebElement host1 = driver.findElement(By.cssSelector("my-paragraph"));
SearchContext root1 = host1.getShadowRoot();

// Only CSS selectors work inside a shadow root — no XPath
List<WebElement> slots = root1.findElements(By.cssSelector("slot"));
slots.forEach(s -> System.out.println("Slot name: " + s.getDomAttribute("name")));

// Light-DOM slotted content is queried from the main document
List<WebElement> slotted = driver.findElements(
    By.cssSelector("my-paragraph [slot]"));
slotted.forEach(e ->
    System.out.println("Slotted content: " + e.getText()));

// Multiple shadow hosts on the same page
List<WebElement> hosts = driver.findElements(By.cssSelector("my-paragraph"));
for (WebElement host : hosts) {
    SearchContext shadow = host.getShadowRoot();
    List<WebElement> children = shadow.findElements(By.cssSelector("*"));
    System.out.println("Shadow children: " + children.size());
}

// Nested shadow DOM (outer host -> outer shadow -> inner host -> inner shadow)
// WebElement outerHost = driver.findElement(By.cssSelector("outer-host"));
// SearchContext outerRoot = outerHost.getShadowRoot();
// WebElement innerHost = outerRoot.findElement(By.cssSelector("inner-host"));
// SearchContext innerRoot = innerHost.getShadowRoot();
// System.out.println(innerRoot.findElement(By.cssSelector("p")).getText());
```

---

## 81. Chat and Live Updates

### 81.1 Live Updates

`/live_updates` appends new list items automatically. Wait for the item count to grow rather than using a fixed sleep.

```java
driver.get("https://the-internet.herokuapp.com/live_updates");

// Record the initial count
int initial = driver.findElements(By.cssSelector("#content li")).size();

// Wait for at least one more item to appear
wait.until(d -> d.findElements(By.cssSelector("#content li")).size() > initial);

int updated = driver.findElements(By.cssSelector("#content li")).size();
System.out.println("Items after update: " + updated);
Assert.assertTrue(updated > initial, "Live update should add new items");
```

### 81.2 Chat

Selenium drives the browser UI; it does not speak WebSocket natively. Test by typing into the input and asserting the message appears in the transcript.

```java
driver.get("https://the-internet.herokuapp.com/chat");

WebElement input = wait.until(
    ExpectedConditions.elementToBeClickable(
        By.cssSelector("input[type='text'], #chat-input")));
input.sendKeys("Hello from Selenium");
input.sendKeys(Keys.ENTER);

WebElement transcript = wait.until(
    ExpectedConditions.visibilityOfElementLocated(
        By.cssSelector("#transcript, .messages")));
wait.until(ExpectedConditions.textToBePresentInElement(
    transcript, "Hello from Selenium"));
System.out.println("Chat transcript: " + transcript.getText());
```

---

## 82. Cookie Consent

Cookie consent banners must be dismissed before interacting with the rest of the page. Set a consent cookie directly to skip the banner in tests that are not testing the banner itself.

```java
driver.get("https://the-internet.herokuapp.com/");

// Skip the banner by injecting the consent cookie before it appears
driver.manage().addCookie(new Cookie.Builder("consent", "accepted")
    .path("/")
    .build());
driver.navigate().refresh();

// Verify the banner is gone
Assert.assertTrue(
    driver.findElements(By.id("cookie-consent")).isEmpty() ||
    !driver.findElement(By.id("cookie-consent")).isDisplayed(),
    "Cookie consent banner should not appear after consent cookie is set");

// --- When you DO want to test the banner itself ---
driver.manage().deleteAllCookies();
driver.navigate().refresh();

WebElement banner = wait.until(
    ExpectedConditions.visibilityOfElementLocated(By.id("cookie-consent")));

// Accept
driver.findElement(By.cssSelector("[data-action='accept'], .accept-cookies")).click();
wait.until(ExpectedConditions.invisibilityOf(banner));

Cookie consent = driver.manage().getCookieNamed("consent");
Assert.assertNotNull(consent, "Consent cookie should be set after accepting");
System.out.println("Consent value: " + consent.getValue());

// Decline flow
driver.manage().deleteAllCookies();
driver.navigate().refresh();
wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("cookie-consent")));
driver.findElement(By.cssSelector("[data-action='decline'], .decline-cookies")).click();
```

---

## 83. Locale and Time Zone

Override the browser's timezone with the CDP Emulation domain so date/time values rendered by JavaScript reflect the target locale.

```java
ChromeDriver driver = new ChromeDriver();
DevTools devTools = driver.getDevTools();
devTools.createSession();

// Set timezone to America/New_York before the page loads
devTools.send(Emulation.setTimezoneOverride("America/New_York"));

driver.get("https://the-internet.herokuapp.com/locale");

// Read what JavaScript sees as the current locale time
String nyTime = (String) ((JavascriptExecutor) driver).executeScript(
    "return new Date().toLocaleString('en-US', {timeZone: 'America/New_York'});");
System.out.println("New York time: " + nyTime);

// If the page renders a date/time element, assert its value
List<WebElement> timeEls = driver.findElements(By.cssSelector("time, #time-display, .clock"));
timeEls.forEach(e -> System.out.println("Page time: " + e.getText()));

// Switch timezone and reload
devTools.send(Emulation.setTimezoneOverride("Asia/Kolkata"));
driver.navigate().refresh();

String istTime = (String) ((JavascriptExecutor) driver).executeScript(
    "return new Date().toLocaleString('en-IN', {timeZone: 'Asia/Kolkata'});");
System.out.println("IST time: " + istTime);

driver.quit();
```

Locale-sensitive number and date formatting can also be tested by injecting `Intl` overrides via `executeScript` or by launching Chrome with `--lang=fr-FR` in the options arguments.

---

## 84. Two-Factor Login (TOTP)

The Two-Factor Login page (`/two_factor_auth`) requires a time-based one-time password (TOTP) after the standard username/password step. Generate the OTP in the test using a TOTP library.

Add to `pom.xml`:

```xml
<dependency>
    <groupId>dev.samstevens.totp</groupId>
    <artifactId>totp</artifactId>
    <version>1.7.1</version>
</dependency>
```

```java
import dev.samstevens.totp.code.DefaultCodeGenerator;
import dev.samstevens.totp.time.SystemTimeProvider;

// The TOTP secret is obtained from the application's QR-code setup step.
// Store it in an environment variable or a secrets manager — never in source code.
String totpSecret = System.getenv("TOTP_SECRET");

DefaultCodeGenerator generator = new DefaultCodeGenerator();
long timeStep = new SystemTimeProvider().getTime() / 30;
String otp = generator.generate(totpSecret, timeStep);
System.out.println("Generated OTP: " + otp);

// Step 1 — standard login
driver.get("https://the-internet.herokuapp.com/login");
driver.findElement(By.id("username")).sendKeys("tomsmith");
driver.findElement(By.id("password")).sendKeys("SuperSecretPassword!");
driver.findElement(By.cssSelector("button.radius")).click();

// Step 2 — OTP entry (adjust locators to the actual 2FA page)
wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("otp")))
    .sendKeys(otp);
driver.findElement(By.cssSelector("button[type='submit']")).click();

wait.until(ExpectedConditions.urlContains("/secure"));
Assert.assertTrue(driver.getCurrentUrl().contains("/secure"),
    "Should reach the secure area after valid OTP");
```

If the OTP expires between generation and submission (30-second window), generate a fresh one and retry. Never hard-code or log OTP secrets.

---

## Practice checklist (sections 53–84)

- [ ] Find a table row by cell text and click its action link (Challenging DOM).
- [ ] Handle a nav bar whose item count changes on every load (Disappearing Elements).
- [ ] Add three elements, count them, then remove them all (Add/Remove Elements).
- [ ] Detect which A/B variant was served without asserting a fixed heading (A/B Testing).
- [ ] Read a non-deterministic flash notification (Notification Messages).
- [ ] Authenticate with Digest Auth using `HasAuthentication` (Digest Authentication).
- [ ] Trigger an exit-intent overlay with a synthetic DOM event (Exit Intent).
- [ ] Submit the forgot-password form and verify the confirmation heading (Forgot Password).
- [ ] Use `checkValidity()` and `validationMessage` to test HTML5 form validation.
- [ ] Capture a JavaScript onload error with the CDP Log domain.
- [ ] Navigate a multi-level jQuery UI menu by hovering each level.
- [ ] Assert every `<img>` has an alt attribute and every input has a `<label>`.
- [ ] Grant geolocation permission via CDP and verify the coordinates appear.
- [ ] Draw on a canvas and read the pixel colour at the centre point.
- [ ] Click an SVG element with Actions and read its bounding box.
- [ ] Upload a file by sending its path to a hidden `<input type="file">`.
- [ ] Trigger a toast notification and wait for it to auto-dismiss.
- [ ] Dispatch a raw `PointerEvent` from JavaScript.
- [ ] Assert a `readonly` field's value does not change after `sendKeys`.
- [ ] Resize the viewport to mobile, tablet and desktop and screenshot each.
- [ ] Record an element's x-position across three reloads to detect shifting.
- [ ] Load a slow page with `EAGER` strategy and monitor network failures via CDP.
- [ ] Click an in-page SPA link and wait for the URL to change.
- [ ] Verify HTTP status codes using `java.net.http.HttpClient`.
- [ ] Download a file from an authenticated endpoint using `HasAuthentication`.
- [ ] Intercept a file download response body with the CDP Network domain.
- [ ] Edit text in a TinyMCE iframe and verify the content with `innerText`.
- [ ] Query content from two shadow roots on the same page.
- [ ] Read live-updating list items by waiting for the count to grow.
- [ ] Set a consent cookie to suppress a cookie banner in unrelated tests.
- [ ] Override the browser timezone with CDP and verify the page renders the correct local time.
- [ ] Generate a TOTP code in the test and complete a two-factor login flow.

---

## 85. Large Form

`/large_form` renders a form with a large number of fields. The challenge is filling them efficiently without hard-coding every locator, and verifying that all fields accept input.

```java
driver.get("https://the-internet.herokuapp.com/large_form");

// Fill every visible text input using its name attribute as the value
List<WebElement> textInputs = driver.findElements(
    By.cssSelector("input[type='text'], input[type='email'], input[type='tel']"));

System.out.println("Text fields found: " + textInputs.size());

for (WebElement input : textInputs) {
    String name        = input.getDomAttribute("name");
    String placeholder = input.getDomAttribute("placeholder");
    String value       = name != null ? name : (placeholder != null ? placeholder : "test");

    input.clear();
    input.sendKeys(value);

    Assert.assertEquals(input.getDomProperty("value"), value,
        "Field '" + name + "' should hold the typed value");
}

// Fill all textareas
for (WebElement ta : driver.findElements(By.tagName("textarea"))) {
    ta.clear();
    ta.sendKeys("Sample text for " + ta.getDomAttribute("name"));
}

// Select first real option in every <select>
for (WebElement sel : driver.findElements(By.tagName("select"))) {
    Select s = new Select(sel);
    if (s.getOptions().size() > 1) {
        s.selectByIndex(1);
    }
}

// Check all unchecked checkboxes
for (WebElement cb : driver.findElements(By.cssSelector("input[type='checkbox']"))) {
    if (!cb.isSelected()) cb.click();
}

// Tab out of the last field to trigger inline validation
if (!textInputs.isEmpty()) {
    textInputs.get(textInputs.size() - 1).sendKeys(Keys.TAB);
}

// Submit
driver.findElement(
    By.cssSelector("button[type='submit'], input[type='submit']")).click();

// No validation errors should be visible
List<WebElement> errors = driver.findElements(
    By.cssSelector(".error, .invalid, [class*='error']"));
Assert.assertTrue(
    errors.stream().noneMatch(WebElement::isDisplayed),
    "No validation errors should appear after filling all fields");
```

For large forms prefer looping over `findElements` rather than locating each field individually. When fields have `name` attributes, build a `Map<String, String>` keyed by name so the same map can be reused across different test-data sets.

- [ ] Loop through all inputs in a large form and fill them from a data map.


---

## Cucumber Sections (86 – 99)

Sections 86–99 cover Cucumber BDD from project setup to full Selenium integration.
Technology baseline: Java 17, Selenium 4.27.0, Cucumber 7.18.1, TestNG 7.10.2.

---

## 86. Cucumber and BDD — Introduction and Project Setup

**BDD (Behaviour-Driven Development)** bridges business stakeholders and developers by expressing test scenarios in plain English using the **Gherkin** language. Cucumber reads `.feature` files and matches each step to a Java method called a **step definition**.

### 86.1 Maven dependencies

```xml
<properties>
    <cucumber.version>7.18.1</cucumber.version>
</properties>

<dependencies>
    <!-- Cucumber Java bindings -->
    <dependency>
        <groupId>io.cucumber</groupId>
        <artifactId>cucumber-java</artifactId>
        <version>${cucumber.version}</version>
        <scope>test</scope>
    </dependency>

    <!-- TestNG integration -->
    <dependency>
        <groupId>io.cucumber</groupId>
        <artifactId>cucumber-testng</artifactId>
        <version>${cucumber.version}</version>
        <scope>test</scope>
    </dependency>

    <!-- PicoContainer for dependency injection between step defs -->
    <dependency>
        <groupId>io.cucumber</groupId>
        <artifactId>cucumber-picocontainer</artifactId>
        <version>${cucumber.version}</version>
        <scope>test</scope>
    </dependency>
</dependencies>
```

### 86.2 Recommended project structure

```
src/
└── test/
    ├── java/
    │   ├── runners/
    │   │   └── TestRunner.java
    │   ├── stepdefs/
    │   │   ├── LoginSteps.java
    │   │   └── Hooks.java
    │   ├── pages/
    │   │   └── LoginPage.java
    │   └── context/
    │       └── TestContext.java
    └── resources/
        ├── features/
        │   └── login.feature
        ├── cucumber.properties
        └── extent.properties
```

`src/test/resources/cucumber.properties`:

```properties
cucumber.publish.quiet=true
cucumber.plugin=pretty,html:target/cucumber-reports/report.html,json:target/cucumber-reports/report.json
```

---

## 87. Gherkin Syntax and Feature Files

A **feature file** (`*.feature`) contains one or more **scenarios** written in Gherkin. Each scenario describes a business behaviour using `Given`, `When`, `Then`, `And` and `But` steps.

```gherkin
# src/test/resources/features/login.feature

@smoke @login
Feature: Login functionality
  As a registered user
  I want to log in with valid credentials
  So that I can access the secure area

  Background:
    Given I am on the login page

  @valid
  Scenario: Valid login redirects to the secure area
    When I enter username "tomsmith" and password "SuperSecretPassword!"
    And  I click the login button
    Then I should be redirected to the secure area
    And  the flash message should contain "You logged into a secure area!"

  @invalid
  Scenario: Invalid credentials show an error
    When I enter username "wrong" and password "wrong"
    And  I click the login button
    Then the flash message should contain "Your username is invalid!"

  @outline
  Scenario Outline: Login with multiple credential sets
    When I enter username "<username>" and password "<password>"
    And  I click the login button
    Then the flash message should contain "<message>"

    Examples:
      | username | password             | message                        |
      | tomsmith | SuperSecretPassword! | You logged into a secure area! |
      | baduser  | badpass              | Your username is invalid!      |
```

**Gherkin keywords:**

| Keyword | Purpose |
|---------|---------|
| `Feature` | Groups related scenarios; describes the business capability |
| `Background` | Steps that run before every scenario in the feature |
| `Scenario` | A single test case |
| `Scenario Outline` | A parameterised scenario template driven by an `Examples` table |
| `Examples` | Data table supplying column values to a `Scenario Outline` |
| `Given` | Precondition / initial system state |
| `When` | Action performed by the actor |
| `Then` | Expected observable outcome |
| `And` / `But` | Continuation of the previous `Given`, `When` or `Then` |
| `@tag` | Label a feature or scenario for filtering |
| `#` | Comment line — ignored by Cucumber |
| `"""` | Doc string — multi-line text argument |
| `\|col\|` | Data table row |

---

## 88. Step Definitions

A **step definition** is a Java method annotated with `@Given`, `@When`, `@Then`, `@And` or `@But`. Cucumber matches the step text using **Cucumber Expressions** (default) or regular expressions.

```java
// src/test/java/stepdefs/LoginSteps.java
import io.cucumber.java.en.*;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import org.testng.Assert;
import java.time.Duration;

public class LoginSteps {

    private final TestContext ctx;          // injected by PicoContainer (§94)

    public LoginSteps(TestContext ctx) {
        this.ctx = ctx;
    }

    @Given("I am on the login page")
    public void iAmOnTheLoginPage() {
        ctx.driver.get("https://the-internet.herokuapp.com/login");
    }

    // {string} captures a double-quoted value from the step text
    @When("I enter username {string} and password {string}")
    public void iEnterCredentials(String username, String password) {
        ctx.driver.findElement(By.id("username")).sendKeys(username);
        ctx.driver.findElement(By.id("password")).sendKeys(password);
    }

    @When("I click the login button")
    public void iClickTheLoginButton() {
        ctx.driver.findElement(By.cssSelector("button.radius")).click();
    }

    @Then("I should be redirected to the secure area")
    public void iShouldBeRedirectedToSecureArea() {
        new WebDriverWait(ctx.driver, Duration.ofSeconds(10))
            .until(ExpectedConditions.urlContains("/secure"));
        Assert.assertTrue(ctx.driver.getCurrentUrl().contains("/secure"));
    }

    @Then("the flash message should contain {string}")
    public void theFlashMessageShouldContain(String expected) {
        String actual = ctx.driver.findElement(By.id("flash")).getText();
        Assert.assertTrue(actual.contains(expected),
            "Flash: '" + actual + "' does not contain '" + expected + "'");
    }
}
```

**Cucumber Expression built-in parameter types:**

| Type | Matches | Java type |
|------|---------|-----------|
| `{int}` | Integer number | `int` / `Integer` |
| `{long}` | Long number | `long` / `Long` |
| `{float}` | Float | `float` / `Float` |
| `{double}` | Double | `double` / `Double` |
| `{string}` | Double-quoted string | `String` |
| `{word}` | Single word (no spaces) | `String` |
| `{bigdecimal}` | BigDecimal | `BigDecimal` |
| `{}` | Anonymous — matches anything | `String` |

---

## 89. Cucumber Runner

The **runner** points Cucumber to the feature files and step definitions, sets the tag filter, and activates report plugins.

### 89.1 TestNG runner

```java
// src/test/java/runners/TestRunner.java
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
    features   = "src/test/resources/features",
    glue       = {"stepdefs"},
    tags       = "@smoke",
    plugin     = {
        "pretty",
        "html:target/cucumber-reports/report.html",
        "json:target/cucumber-reports/report.json",
        "junit:target/cucumber-reports/report.xml"
    },
    monochrome = true,
    dryRun     = false
)
public class TestRunner extends AbstractTestNGCucumberTests { }
```

### 89.2 JUnit 5 runner (alternative)

```java
import org.junit.platform.suite.api.*;
import static io.cucumber.junit.platform.engine.Constants.*;

@Suite
@IncludeEngines("cucumber")
@SelectClasspathResource("features")
@ConfigurationParameter(key = GLUE_PROPERTY_NAME,          value = "stepdefs")
@ConfigurationParameter(key = PLUGIN_PROPERTY_NAME,        value = "pretty,html:target/cucumber-reports/report.html")
@ConfigurationParameter(key = FILTER_TAGS_PROPERTY_NAME,   value = "@smoke")
public class JUnitTestRunner { }
```

### 89.3 `@CucumberOptions` attributes

| Attribute | Purpose |
|-----------|---------|
| `features` | Path(s) to `.feature` files or directories |
| `glue` | Package(s) containing step definitions and hooks |
| `tags` | Tag expression to include or exclude scenarios |
| `plugin` | Report formats and their output paths |
| `monochrome` | Strips ANSI colour codes from console output |
| `dryRun` | Validates all steps have definitions without executing them |
| `stepNotifications` | Enables `@BeforeStep` / `@AfterStep` hook calls |
| `publish` | Publishes results to Cucumber Reports cloud |

---

## 90. Hooks

**Hooks** run automatically before or after scenarios or individual steps. Tag hooks to limit execution to matching scenarios.

```java
// src/test/java/stepdefs/Hooks.java
import io.cucumber.java.*;
import org.openqa.selenium.*;

public class Hooks {

    private final TestContext ctx;

    public Hooks(TestContext ctx) {
        this.ctx = ctx;
    }

    // Runs before every scenario — set up WebDriver
    @Before(order = 1)
    public void setUp(Scenario scenario) {
        ctx.scenario = scenario;
        ctx.driver   = new ChromeDriver();
        ctx.driver.manage().window().maximize();
        System.out.println("▶  Starting: " + scenario.getName());
    }

    // Runs after every scenario — capture screenshot on failure then quit
    @After(order = 1)
    public void tearDown(Scenario scenario) {
        if (scenario.isFailed() && ctx.driver != null) {
            byte[] screenshot = ((TakesScreenshot) ctx.driver)
                .getScreenshotAs(OutputType.BYTES);
            scenario.attach(screenshot, "image/png", "failure-screenshot");
        }
        if (ctx.driver != null) ctx.driver.quit();
    }

    // Tagged hook — navigate to login only for @login scenarios
    @Before("@login")
    public void navigateToLogin() {
        ctx.driver.get("https://the-internet.herokuapp.com/login");
    }

    // Step-level hooks (requires stepNotifications = true in runner)
    @BeforeStep
    public void beforeStep(Scenario scenario) {
        System.out.println("   step in: " + scenario.getName());
    }

    @AfterStep
    public void afterStep(Scenario scenario) {
        if (scenario.isFailed()) {
            System.out.println("   ✗ step failed");
        }
    }

    // Global hooks — run once per Cucumber run
    @BeforeAll
    public static void globalSetUp() {
        System.out.println("=== Suite started ===");
    }

    @AfterAll
    public static void globalTearDown() {
        System.out.println("=== Suite finished ===");
    }
}
```

**Hook execution order:**

| Annotation | When it runs | Note |
|-----------|-------------|------|
| `@BeforeAll` | Once before the entire Cucumber run | `static` method |
| `@Before(order=N)` | Before each scenario | Lower `order` runs first |
| `@BeforeStep` | Before each step | Needs `stepNotifications=true` |
| `@AfterStep` | After each step | Needs `stepNotifications=true` |
| `@After(order=N)` | After each scenario | Higher `order` runs first |
| `@AfterAll` | Once after the entire Cucumber run | `static` method |

`Scenario` parameter in `@Before` / `@After` gives access to `scenario.getName()`, `scenario.isFailed()`, `scenario.attach()` and `scenario.log()`.

---

## 91. Tags and Filtering

Tags annotate features, scenarios and outlines. Use tag expressions to include or exclude scenarios at run time.

```gherkin
@smoke
Feature: Checkout

  @happy-path @payment
  Scenario: Successful card payment
    ...

  @negative @wip
  Scenario: Expired card shows error
    ...
```

**Tag expression syntax:**

| Expression | Runs |
|-----------|------|
| `@smoke` | Scenarios tagged `@smoke` |
| `@smoke and @login` | Scenarios tagged with both |
| `@smoke or @regression` | Scenarios tagged with either |
| `not @wip` | Scenarios not tagged `@wip` |
| `@smoke and not @wip` | Smoke scenarios that are not in progress |

**Run by tag from Maven:**
```bash
mvn test -Dcucumber.filter.tags="@smoke"
mvn test -Dcucumber.filter.tags="@smoke and not @wip"
mvn test -Dcucumber.filter.tags="@regression or @smoke"
```

**In `cucumber.properties`:**
```properties
cucumber.filter.tags=@smoke and not @wip
cucumber.publish.quiet=true
```

**In `@CucumberOptions`:**
```java
@CucumberOptions(tags = "@smoke and not @wip")
```

---

## 92. Scenario Outline and Data Tables

### 92.1 Scenario Outline with Examples

`Scenario Outline` runs the same steps once per row in the `Examples` table. Placeholders are `<columnName>`.

```gherkin
Scenario Outline: Login with different credential sets
  Given I am on the login page
  When  I enter username "<username>" and password "<password>"
  And   I click the login button
  Then  the flash message should contain "<message>"

  Examples:
    | username | password             | message                        |
    | tomsmith | SuperSecretPassword! | You logged into a secure area! |
    | baduser  | badpass              | Your username is invalid!      |
```

### 92.2 Data Tables

A **Data Table** passes a structured table of values to a single step. The step method receives a `DataTable` parameter.

```gherkin
When I fill in the registration form:
  | field     | value             |
  | firstName | John              |
  | lastName  | Smith             |
  | email     | john@example.com  |
```

```java
import io.cucumber.datatable.DataTable;

@When("I fill in the registration form:")
public void iFillInTheForm(DataTable dataTable) {

    // Map where first column = field name, second = value
    Map<String, String> fields = dataTable.asMap(String.class, String.class);
    fields.forEach((name, value) -> {
        WebElement input = ctx.driver.findElement(By.name(name));
        input.clear();
        input.sendKeys(value);
    });
}
```

**DataTable conversion methods:**

| Method | Input shape | Returns |
|--------|------------|---------|
| `asList(String.class)` | Single column | `List<String>` |
| `asLists(String.class)` | Multiple columns | `List<List<String>>` raw rows |
| `asMap(String.class, String.class)` | 2 columns (no header) | `Map<String, String>` |
| `asMaps(String.class, String.class)` | Header row + data rows | `List<Map<String, String>>` |

---

## 93. Background

`Background` contains steps that run before every `Scenario` in a feature. Use it for business-readable setup that belongs in the feature context.

```gherkin
Feature: Secure area actions

  Background:
    Given I am logged in as "tomsmith" with password "SuperSecretPassword!"

  Scenario: Logged-in user sees the secure area heading
    Then I should see the heading "Secure Area"

  Scenario: Logged-in user can log out
    When  I click the logout button
    Then  the flash message should contain "You logged out"
```

```java
@Given("I am logged in as {string} with password {string}")
public void iAmLoggedInAs(String user, String pass) {
    ctx.driver.get("https://the-internet.herokuapp.com/login");
    ctx.driver.findElement(By.id("username")).sendKeys(user);
    ctx.driver.findElement(By.id("password")).sendKeys(pass);
    ctx.driver.findElement(By.cssSelector("button.radius")).click();
    new WebDriverWait(ctx.driver, Duration.ofSeconds(10))
        .until(ExpectedConditions.urlContains("/secure"));
}
```

**Background vs `@Before` hook:**

| | `Background` | `@Before` hook |
|--|-------------|----------------|
| Visible in Cucumber report | ✅ Yes — shown as steps | ❌ No — hidden |
| Business readable | ✅ Yes | ❌ No |
| Can be tagged | ❌ No | ✅ Yes |
| Suitable for non-UI setup (DB, API) | ❌ Not ideal | ✅ Better |
| Runs for every scenario in the feature | ✅ Yes | ✅ Yes (if untagged) |

---

## 94. Sharing State Between Step Definitions

Cucumber creates a **new instance of each step definition class per scenario**. To share `WebDriver` and other state across multiple step definition classes, use **PicoContainer** dependency injection — the simplest DI option for Cucumber.

### 94.1 TestContext — shared state holder

```java
// src/test/java/context/TestContext.java
import io.cucumber.java.Scenario;
import org.openqa.selenium.WebDriver;

public class TestContext {
    public WebDriver driver;
    public Scenario  scenario;
    // Add any shared state: API responses, cart totals, logged-in user, etc.
}
```

### 94.2 Injecting TestContext via PicoContainer

PicoContainer is auto-detected when `cucumber-picocontainer` is on the classpath. No configuration is required — just declare the dependency in the constructor.

```java
// Step definition class A
public class LoginSteps {
    private final TestContext ctx;

    public LoginSteps(TestContext ctx) {    // PicoContainer injects the same instance
        this.ctx = ctx;
    }

    @Given("I am on the login page")
    public void iAmOnLoginPage() {
        ctx.driver.get("https://the-internet.herokuapp.com/login");
    }
}

// Step definition class B — receives the SAME TestContext instance
public class SecureAreaSteps {
    private final TestContext ctx;

    public SecureAreaSteps(TestContext ctx) {
        this.ctx = ctx;
    }

    @Then("I should see the heading {string}")
    public void iShouldSeeHeading(String text) {
        String heading = ctx.driver.findElement(By.tagName("h2")).getText();
        Assert.assertEquals(heading, text);
    }
}
```

Cucumber + PicoContainer creates **one `TestContext` instance per scenario** and injects it into every step definition class that requests it — no `ThreadLocal` or static fields needed.

---

## 95. Page Object Model with Cucumber

Combine the POM pattern (§23, §46) with Cucumber by storing page objects inside `TestContext`, so every step definition class can access them without re-instantiation.

```java
// Extended TestContext with page objects
public class TestContext {
    public final WebDriver      driver;
    public final LoginPage      loginPage;
    public final SecureAreaPage secureAreaPage;
    public Scenario             scenario;

    public TestContext() {
        driver         = new ChromeDriver();
        loginPage      = new LoginPage(driver);
        secureAreaPage = new SecureAreaPage(driver);
    }
}
```

```java
// Step definitions delegate to page objects
public class LoginSteps {
    private final TestContext ctx;
    public LoginSteps(TestContext ctx) { this.ctx = ctx; }

    @Given("I open the login page")
    public void iOpenTheLoginPage() {
        ctx.loginPage.open();
    }

    @When("I log in with username {string} and password {string}")
    public void iLogIn(String user, String pass) {
        ctx.loginPage.enterUsername(user);
        ctx.loginPage.enterPassword(pass);
        ctx.loginPage.clickLogin();
    }

    @Then("I should be on the secure area")
    public void iShouldBeOnSecureArea() {
        Assert.assertTrue(ctx.secureAreaPage.isLoaded(),
            "Expected to be on /secure page");
    }

    @Then("the message should contain {string}")
    public void theMessageShouldContain(String expected) {
        Assert.assertTrue(ctx.loginPage.getMessage().contains(expected));
    }
}
```

---

## 96. Cucumber Reporting

### 96.1 Built-in reports

```java
@CucumberOptions(
    plugin = {
        "pretty",                                        // coloured console
        "html:target/cucumber-reports/cucumber.html",   // HTML report
        "json:target/cucumber-reports/cucumber.json",   // JSON (for CI ingestion)
        "junit:target/cucumber-reports/cucumber.xml"    // JUnit XML (for Jenkins)
    }
)
```

### 96.2 Extent Reports with Cucumber adapter

```xml
<dependency>
    <groupId>tech.grasshopper</groupId>
    <artifactId>extentreports-cucumber7-adapter</artifactId>
    <version>1.14.0</version>
    <scope>test</scope>
</dependency>
```

`src/test/resources/extent.properties`:
```properties
extent.reporter.spark.start=true
extent.reporter.spark.out=target/extent-reports/index.html
screenshot.dir=target/screenshots/
screenshot.rel.path=../../screenshots/
```

Add to `@CucumberOptions`:
```java
plugin = { "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:" }
```

### 96.3 Allure with Cucumber 7

```xml
<dependency>
    <groupId>io.qameta.allure</groupId>
    <artifactId>allure-cucumber7-jvm</artifactId>
    <version>2.27.0</version>
    <scope>test</scope>
</dependency>
```

```java
plugin = { "io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm" }
```

```bash
mvn test
allure serve target/allure-results    # opens the report in a browser
```

Allure supports Cucumber-specific annotations: `@Epic`, `@Feature`, `@Story`, `@Severity` can be added to step definition methods or classes.

---

## 97. Parallel Execution with Cucumber

### 97.1 Parallel scenarios (TestNG)

Override `scenarios()` in the runner to enable parallel scenario execution:

```java
@CucumberOptions(
    features = "src/test/resources/features",
    glue     = "stepdefs",
    plugin   = {"pretty", "html:target/cucumber-reports/report.html"}
)
public class ParallelTestRunner extends AbstractTestNGCucumberTests {

    @Override
    @DataProvider(parallel = true)
    public Object[][] scenarios() {
        return super.scenarios();
    }
}
```

`testng.xml`:
```xml
<suite name="CucumberParallel" data-provider-thread-count="4">
    <test name="All">
        <classes>
            <class name="runners.ParallelTestRunner"/>
        </classes>
    </test>
</suite>
```

### 97.2 Thread-safe WebDriver with TestContext

When PicoContainer is used, Cucumber creates a **new `TestContext` per scenario**. Because each scenario has its own context (and therefore its own `WebDriver`), there is no need for `ThreadLocal` — parallelism is safe by default.

```java
public class TestContext {
    public final WebDriver driver;

    public TestContext() {
        // A new driver is created for each scenario automatically
        driver = new ChromeDriver(new ChromeOptions()
            .addArguments("--headless=new", "--window-size=1920,1080"));
    }
}
```

Tear down in `@After`:
```java
@After
public void tearDown() {
    if (ctx.driver != null) ctx.driver.quit();
}
```

### 97.3 Parallel features (JUnit 5)

```properties
# junit-platform.properties
cucumber.execution.parallel.enabled=true
cucumber.execution.parallel.config.strategy=fixed
cucumber.execution.parallel.config.fixed.parallelism=4
```

---

## 98. Custom Parameter Types

**Custom parameter types** map a fragment of step text to a Java domain object instead of a plain `String`, making step definitions more type-safe and expressive.

```java
// src/test/java/stepdefs/ParameterTypes.java
import io.cucumber.java.ParameterType;

public class ParameterTypes {

    // {browser} maps "chrome", "firefox" or "edge" to a validated String
    @ParameterType("chrome|firefox|edge")
    public String browser(String name) {
        return name.toLowerCase();
    }

    // {user} maps a role name to a User record
    @ParameterType("admin|guest|standard")
    public User user(String role) {
        return switch (role) {
            case "admin"    -> new User("tomsmith", "SuperSecretPassword!");
            case "guest"    -> new User("guest",    "guest123");
            default         -> new User("standard", "std123");
        };
    }
}
```

```gherkin
Scenario: Admin logs in on Chrome
  Given I open a chrome browser
  When  I log in as an admin user
  Then  I should be on the secure area
```

```java
@Given("I open a {browser} browser")
public void iOpenBrowser(String browser) {
    ctx.driver = DriverFactory.createDriver(browser, false);
}

@When("I log in as an {user} user")
public void iLogInAs(User user) {
    ctx.loginPage.open().login(user.username(), user.password());
}
```

---

## 99. Cucumber with Selenium — Complete End-to-End Example

This section ties together feature file, step definitions, TestContext, POM and runner into a single runnable flow.

### Feature file

```gherkin
# src/test/resources/features/login.feature
@smoke
Feature: Login

  @valid-login
  Scenario: Valid credentials log the user in
    Given I open the login page
    When  I log in with "tomsmith" and "SuperSecretPassword!"
    Then  I should land on the secure area
    And   the page should show "You logged into a secure area!"

  @invalid-login
  Scenario: Invalid credentials show an error
    Given I open the login page
    When  I log in with "bad" and "bad"
    Then  the page should show "Your username is invalid!"
```

### TestContext

```java
public class TestContext {
    public WebDriver driver;
    public Scenario  scenario;
}
```

### Hooks

```java
public class Hooks {
    private final TestContext ctx;
    public Hooks(TestContext ctx) { this.ctx = ctx; }

    @Before
    public void setUp(Scenario scenario) {
        ctx.scenario = scenario;
        ctx.driver   = new ChromeDriver();
        ctx.driver.manage().window().maximize();
    }

    @After
    public void tearDown(Scenario scenario) {
        if (scenario.isFailed() && ctx.driver != null) {
            scenario.attach(
                ((TakesScreenshot) ctx.driver).getScreenshotAs(OutputType.BYTES),
                "image/png", "failure");
        }
        if (ctx.driver != null) ctx.driver.quit();
    }
}
```

### Step definitions

```java
public class LoginSteps {
    private final TestContext ctx;
    public LoginSteps(TestContext ctx) { this.ctx = ctx; }

    @Given("I open the login page")
    public void iOpenLoginPage() {
        ctx.driver.get("https://the-internet.herokuapp.com/login");
    }

    @When("I log in with {string} and {string}")
    public void iLogIn(String user, String pass) {
        ctx.driver.findElement(By.id("username")).sendKeys(user);
        ctx.driver.findElement(By.id("password")).sendKeys(pass);
        ctx.driver.findElement(By.cssSelector("button.radius")).click();
    }

    @Then("I should land on the secure area")
    public void iShouldLandOnSecureArea() {
        new WebDriverWait(ctx.driver, Duration.ofSeconds(10))
            .until(ExpectedConditions.urlContains("/secure"));
        Assert.assertTrue(ctx.driver.getCurrentUrl().contains("/secure"));
    }

    @Then("the page should show {string}")
    public void thePageShouldShow(String text) {
        String flash = new WebDriverWait(ctx.driver, Duration.ofSeconds(5))
            .until(ExpectedConditions.visibilityOfElementLocated(By.id("flash")))
            .getText();
        Assert.assertTrue(flash.contains(text),
            "Expected '" + text + "' but got: '" + flash + "'");
    }
}
```

### Runner

```java
@CucumberOptions(
    features   = "src/test/resources/features",
    glue       = {"stepdefs", "context"},
    tags       = "@smoke",
    plugin     = {
        "pretty",
        "html:target/cucumber-reports/report.html",
        "json:target/cucumber-reports/report.json"
    },
    monochrome = true
)
public class TestRunner extends AbstractTestNGCucumberTests { }
```

### Run from the command line

```bash
# Run all @smoke scenarios
mvn test -Dcucumber.filter.tags="@smoke"

# Run only the valid-login scenario
mvn test -Dcucumber.filter.tags="@valid-login"

# Dry run — verify every step has a definition
mvn test -Dcucumber.options="--dry-run"

# Generate and open Allure report
mvn test && allure serve target/allure-results
```

---

## Practice checklist (sections 86 – 99)

- [ ] Add `cucumber-java`, `cucumber-testng` and `cucumber-picocontainer` to `pom.xml`.
- [ ] Write a `.feature` file with `Feature`, `Background`, `Scenario` and `Scenario Outline`.
- [ ] Use all five Gherkin step keywords: `Given`, `When`, `Then`, `And`, `But`.
- [ ] Write step definitions using `{string}`, `{int}` and `{word}` parameter types.
- [ ] Create a TestNG runner with `@CucumberOptions` pointing to features and glue packages.
- [ ] Run the suite with `dryRun = true` to check for missing step definitions.
- [ ] Add `@Before` and `@After` hooks that set up and quit the WebDriver.
- [ ] Add a tagged hook (`@Before("@login")`) that pre-navigates to a specific page.
- [ ] Attach a failure screenshot inside `@After` using `scenario.attach()`.
- [ ] Add `@BeforeAll` and `@AfterAll` global hooks.
- [ ] Tag scenarios `@smoke`, `@regression` and `@wip`; run only `@smoke and not @wip`.
- [ ] Run a specific tag from the Maven command line with `-Dcucumber.filter.tags`.
- [ ] Write a `Scenario Outline` with an `Examples` table of three credential rows.
- [ ] Pass a Data Table to a step and read it with `asMaps()`.
- [ ] Extract common pre-condition steps into a `Background`.
- [ ] Compare `Background` to `@Before` hook for a UI vs non-UI setup case.
- [ ] Create a `TestContext` class and inject it into two step definition classes via PicoContainer.
- [ ] Verify both step definition classes share the same `WebDriver` instance.
- [ ] Store page objects inside `TestContext` and use them from step definitions.
- [ ] Generate the built-in HTML report and open it after a test run.
- [ ] Integrate Extent Reports or Allure with the Cucumber runner.
- [ ] Override `scenarios()` with `@DataProvider(parallel = true)` and run four scenarios in parallel.
- [ ] Confirm that parallel runs do not share a `WebDriver` instance across threads.
- [ ] Create a `@ParameterType` that maps `"admin"` / `"guest"` to a `User` object.
- [ ] Run the complete end-to-end example (§99) and verify both scenarios pass.


---

## 100. Cucumber Expressions — Optional Text, Alternation and Escaping

Cucumber Expressions are simpler than regular expressions for most step text. They support optional words, alternations and escaping.

### 100.1 Optional text

Wrap optional words in parentheses. The step matches whether or not the word is present.

```java
// Matches: "I have 1 cucumber" AND "I have 3 cucumbers"
@Given("I have {int} cucumber(s) in my basket")
public void iHaveCucumbers(int count) {
    System.out.println("Count: " + count);
}
```

### 100.2 Alternation

Use `/` to allow either word.

```java
// Matches: "I have a flight" AND "I have a car"
@When("I book a flight/car to {string}")
public void iBookAFlightOrCar(String destination) { }

// Matches: "it costs" AND "it cost"
@Then("it cost(s) {double} dollars")
public void itCosts(double amount) { }
```

### 100.3 Escaping special characters

Escape `{`, `(`, `/` and `\` when you need them as literal characters.

```java
// Matches literal: "value is {dynamic}"
@Then("value is \{dynamic\}")
public void valueIsDynamic() { }

// Matches literal: "50% discount"
@Then("{int}% discount is applied")
public void percentDiscount(int pct) { }
```

### 100.4 Anonymous parameter `{}`

Matches any text, returned as `String`. Use when no other type fits.

```java
// Matches any single word or phrase not in quotes
@Then("the status is {}")
public void theStatusIs(String status) {
    System.out.println("Status: " + status);
}
```

### 100.5 Parameter type precedence

When multiple step definitions could match, Cucumber throws `AmbiguousStepDefinitionsException`. Keep step text unique or use regex anchors.

```java
// TOO BROAD — clashes with other {string} steps
@Given("{string}")
public void generic(String text) { }   // avoid this

// PRECISE — no ambiguity
@Given("the page title is {string}")
public void thePageTitleIs(String title) { }
```

---

## 101. Regular Expressions in Step Definitions

Use a regular expression instead of a Cucumber Expression when you need character classes, repetition, anchors or lookaheads.

```java
import java.util.regex.*;

// Full regex: anchor with ^ and $
@Given("^I have (\d+) items? in my cart$")
public void iHaveItemsInCart(int count) { }

// Named capture group (Java 7+)
@When("^I navigate to the (?<page>\w+) page$")
public void iNavigateToPage(String page) { }

// Optional group
@Then("^the (error )?message is displayed$")
public void messageIsDisplayed(String optional) {
    // optional is null when "error " is absent
    System.out.println("Optional part: " + optional);
}

// Character class
@When("^I click the (submit|cancel|reset) button$")
public void iClickButton(String button) { }
```

**Choosing between Cucumber Expressions and regex:**

| Use case | Prefer |
|---------|--------|
| Simple text with parameter slots | Cucumber Expression |
| Character classes `[a-z]`, `\d+` | Regex |
| Lookahead / lookbehind | Regex |
| Alternation of full words | Either (`/` in CE or `\|` in regex) |
| Optional section of text | Either (`()` in CE or `(?:...)?` in regex) |

---

## 102. Doc Strings

A **Doc String** passes a multi-line block of text to a step as a single `String` or `DocString` argument. Delimit with `"""` on its own line; optionally annotate the content type.

```gherkin
Given the following HTML fragment:
  """html
  <div class="flash success">
    You logged into a secure area!
  </div>
  """

And the following JSON payload:
  """json
  {
    "username": "tomsmith",
    "password": "SuperSecretPassword!"
  }
  """
```

### 102.1 Receiving as String

```java
@Given("the following HTML fragment:")
public void theFollowingHtmlFragment(String docString) {
    // docString contains the raw text without the """ delimiters
    System.out.println(docString);
    Assert.assertTrue(docString.contains("You logged into"));
}
```

### 102.2 Receiving as DocString (with content type)

```java
import io.cucumber.docstring.DocString;

@Given("the following JSON payload:")
public void theFollowingJsonPayload(DocString docString) {
    System.out.println("Content type : " + docString.getContentType()); // "json"
    System.out.println("Content      : " + docString.getContent());

    // Convert to a typed object (see §104 for @DocStringType)
    String json = docString.getContent();
}
```

### 102.3 Indentation

Cucumber strips leading whitespace equal to the indentation of the opening `"""`. Content indented further than the delimiter retains its relative indentation.

---

## 103. @DataTableType Transformer

`@DataTableType` converts table rows into domain objects automatically, so step definitions receive a `List<YourClass>` instead of `List<Map<String,String>>`.

```gherkin
Given the following users exist in the system:
  | username  | password             | role  |
  | tomsmith  | SuperSecretPassword! | admin |
  | janedoe   | Password123          | user  |
```

```java
// 1. Define the domain object
public record User(String username, String password, String role) {}

// 2. Register the converter in a step def or dedicated class
import io.cucumber.java.DataTableType;

public class Transformers {

    @DataTableType
    public User userEntry(Map<String, String> entry) {
        return new User(
            entry.get("username"),
            entry.get("password"),
            entry.get("role")
        );
    }
}

// 3. Step definition receives List<User> directly
@Given("the following users exist in the system:")
public void theFollowingUsersExist(List<User> users) {
    for (User u : users) {
        System.out.println(u.username() + " / " + u.role());
    }
}
```

### 103.1 Single-object conversion (one row)

```java
@DataTableType
public Address address(Map<String, String> entry) {
    return new Address(entry.get("street"), entry.get("city"), entry.get("postcode"));
}

// Step receives one Address when the table has a single data row
@Given("my delivery address is:")
public void myDeliveryAddressIs(Address address) {
    System.out.println(address.city());
}
```

### 103.2 Replacing default String conversion

```java
// Override Cucumber's default cell-to-String conversion
@DataTableType(replaceWithEmptyString = "[blank]")
public String stringEntry(String cell) {
    return cell;
}
```

---

## 104. @DocStringType Transformer

`@DocStringType` converts a Doc String with a specific content type annotation into a Java object automatically.

```gherkin
Given the API request body:
  """json
  {"username": "tomsmith", "password": "SuperSecretPassword!"}
  """
```

```java
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.cucumber.java.DocStringType;

public class Transformers {

    private static final ObjectMapper MAPPER = new ObjectMapper();

    // The method name must match the content-type annotation in the feature file
    @DocStringType
    public JsonNode json(String docString) throws Exception {
        return MAPPER.readTree(docString);
    }
}

// Step definition receives a parsed JsonNode directly
@Given("the API request body:")
public void theApiRequestBody(JsonNode body) {
    String username = body.get("username").asText();
    Assert.assertEquals(username, "tomsmith");
}
```

**Multiple content types:**

```java
@DocStringType
public Document xml(String docString) {
    // parse XML string into a Document
    return DocumentBuilderFactory.newInstance()
        .newDocumentBuilder()
        .parse(new InputSource(new StringReader(docString)));
}
```

---

## 105. Scenario Outline — Advanced

### 105.1 Multiple tagged Examples blocks

A single `Scenario Outline` can have multiple `Examples` blocks, each with its own tag.

```gherkin
@login
Scenario Outline: Login behaviour
  Given I am on the login page
  When  I log in with "<username>" and "<password>"
  Then  the page shows "<message>"

  @smoke @valid
  Examples: Valid credentials
    | username | password             | message                        |
    | tomsmith | SuperSecretPassword! | You logged into a secure area! |

  @regression @invalid
  Examples: Invalid credentials
    | username | password  | message                   |
    | baduser  | badpass   | Your username is invalid! |
    | tomsmith | wrongpass | Your password is invalid! |
```

Run only the valid examples:
```bash
mvn test -Dcucumber.filter.tags="@valid"
```

### 105.2 Examples with a description

```gherkin
Examples: Boundary values
  # These values test the minimum and maximum input lengths
  | username  | password |
  | a         | p        |
  | abcdefgh  | password |
```

### 105.3 Scenario Outline with DataTable inside a step

Each outline row can supply a table cell that feeds into a DataTable step by embedding JSON or CSV inside the cell value and parsing it in the step definition.

```gherkin
Scenario Outline: Fill form for different users
  Given I fill the form with these details:
    | name  | <name>  |
    | email | <email> |

  Examples:
    | name  | email            |
    | Alice | alice@test.com   |
    | Bob   | bob@test.com     |
```

---

## 106. Scenario Object — All Methods

The `Scenario` object (passed to `@Before` and `@After` hooks) exposes metadata and an attachment API.

```java
@Before
public void setUp(Scenario scenario) {
    // Identify the scenario
    System.out.println("ID      : " + scenario.getId());
    System.out.println("Name    : " + scenario.getName());
    System.out.println("URI     : " + scenario.getUri());
    System.out.println("Line    : " + scenario.getLine());

    // All tags on the scenario and its feature
    Set<String> tags = (Set<String>) scenario.getSourceTagNames();
    System.out.println("Tags    : " + tags);

    // Check for a specific tag
    if (tags.contains("@headless")) {
        System.out.println("Running headless");
    }
}

@After
public void tearDown(Scenario scenario) {
    // Final status
    System.out.println("Status  : " + scenario.getStatus());   // PASSED, FAILED, SKIPPED, PENDING
    System.out.println("Failed  : " + scenario.isFailed());

    // Log a message into the report
    scenario.log("WebDriver session ended at: " + java.time.LocalTime.now());

    // Attach a screenshot (bytes)
    if (scenario.isFailed()) {
        byte[] png = ((TakesScreenshot) driver)
            .getScreenshotAs(OutputType.BYTES);
        scenario.attach(png, "image/png", "failure-screenshot");
    }

    // Attach any file content (e.g. page source as text)
    scenario.attach(driver.getPageSource().getBytes(), "text/html", "page-source");
}
```

**`Scenario` method reference:**

| Method | Returns | Description |
|--------|---------|-------------|
| `getId()` | `String` | Unique scenario ID |
| `getName()` | `String` | Scenario title |
| `getUri()` | `URI` | Path to the feature file |
| `getLine()` | `int` | Line number of the scenario keyword |
| `getSourceTagNames()` | `Collection<String>` | All tags (feature + scenario) |
| `getStatus()` | `Status` | `PASSED`, `FAILED`, `SKIPPED`, `PENDING`, `AMBIGUOUS` |
| `isFailed()` | `boolean` | `true` when status is FAILED |
| `log(String)` | `void` | Writes a message to the report |
| `attach(byte[], mimeType, name)` | `void` | Attaches binary data to the report |

---

## 107. Re-running Failed Scenarios

The `@rerun:` plugin writes the URI and line number of every failed scenario to a text file. A second run reads that file to execute only those scenarios.

### 107.1 Configure the rerun plugin

```java
@CucumberOptions(
    features = "src/test/resources/features",
    glue     = "stepdefs",
    plugin   = {
        "pretty",
        "html:target/cucumber-reports/report.html",
        "@rerun:target/rerun.txt"              // writes failed scenario locations
    }
)
public class TestRunner extends AbstractTestNGCucumberTests { }
```

### 107.2 Re-run only the failures

```bash
# First run — produces target/rerun.txt
mvn test

# Second run — re-runs only failed scenarios
mvn test -Dcucumber.features="@target/rerun.txt"
```

The `rerun.txt` format is one `path/to/feature.feature:lineNumber` per line.

### 107.3 Automated retry in CI

```yaml
# GitHub Actions
- name: Run tests
  run: mvn test

- name: Re-run failures
  if: failure()
  run: mvn test -Dcucumber.features="@target/rerun.txt"
```

---

## 108. Pending and Undefined Steps

### 108.1 Pending steps

Throw `PendingException` inside a step definition to mark a step as "not yet implemented". Cucumber reports the scenario as `PENDING` without failing the build.

```java
import io.cucumber.java.PendingException;

@When("I complete the payment with Apple Pay")
public void iCompletePaymentWithApplePay() {
    throw new PendingException("Apple Pay integration not yet implemented");
}
```

### 108.2 Undefined steps — generating snippets

When Cucumber encounters a step with no matching definition it prints a snippet. Use `--dry-run` to generate all missing snippets at once.

```bash
# Print all missing step definition snippets
mvn test -Dcucumber.options="--dry-run --snippets camelcase"
```

Output example:
```java
@When("I complete the payment with Apple Pay")
public void iCompleteThePaymentWithApplePay() {
    // Write code here that turns the phrase above into concrete actions
    throw new io.cucumber.java.PendingException();
}
```

### 108.3 Snippet style options

| Style | Method name |
|-------|------------|
| `camelcase` (default) | `iCompleteThePaymentWithApplePay` |
| `underscore` | `i_complete_the_payment_with_apple_pay` |

Set in `cucumber.properties`:
```properties
cucumber.snippet-type=camelcase
```

---

## 109. Cucumber Configuration — Complete Reference

All settings can be provided in `cucumber.properties`, as `@CucumberOptions` attributes, or overridden by `-D` system properties at run time. System properties take highest precedence.

`src/test/resources/cucumber.properties`:

```properties
# Feature file locations
cucumber.features=src/test/resources/features

# Step definition and hook packages
cucumber.glue=stepdefs,context

# Tag expression
cucumber.filter.tags=@smoke and not @wip

# Report plugins (comma-separated)
cucumber.plugin=pretty,html:target/cucumber-reports/report.html,json:target/cucumber-reports/report.json

# Strip ANSI colour from console output
cucumber.monochrome=true

# Validate steps exist without executing them
cucumber.execution.dry-run=false

# Snippet naming style: camelcase | underscore
cucumber.snippet-type=camelcase

# Suppress the Cucumber Reports cloud publish banner
cucumber.publish.quiet=true

# Enable @BeforeStep / @AfterStep hooks
cucumber.execution.order=random          # random | reverse | defined (default)
```

**`@CucumberOptions` ↔ system property mapping:**

| `@CucumberOptions` attribute | System property |
|-----------------------------|-----------------|
| `features` | `cucumber.features` |
| `glue` | `cucumber.glue` |
| `tags` | `cucumber.filter.tags` |
| `plugin` | `cucumber.plugin` |
| `monochrome` | `cucumber.monochrome` |
| `dryRun` | `cucumber.execution.dry-run` |
| `publish` | `cucumber.publish.enabled` |
| `stepNotifications` | `cucumber.plugin` (add `@rerun:...`) |

**Override at run time:**
```bash
mvn test -Dcucumber.filter.tags="@regression" -Dcucumber.execution.dry-run=false
```

---

## 110. Cucumber with Spring Boot

Use `cucumber-spring` when the application under test or its test utilities are managed by Spring. Cucumber shares the Spring `ApplicationContext` across all step definitions in a scenario.

```xml
<dependency>
    <groupId>io.cucumber</groupId>
    <artifactId>cucumber-spring</artifactId>
    <version>${cucumber.version}</version>
    <scope>test</scope>
</dependency>
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-test</artifactId>
    <scope>test</scope>
</dependency>
```

### 110.1 Spring context configuration class

Exactly one class in the `glue` package must carry `@CucumberContextConfiguration`:

```java
import io.cucumber.spring.CucumberContextConfiguration;
import org.springframework.boot.test.context.SpringBootTest;

@CucumberContextConfiguration
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class CucumberSpringConfig {
    // This class is the Spring Boot test entry point for Cucumber
}
```

### 110.2 Injecting Spring beans into step definitions

```java
import org.springframework.beans.factory.annotation.Autowired;

public class LoginSteps {

    @Autowired
    private WebDriver driver;              // Spring-managed WebDriver bean

    @Autowired
    private LoginPage loginPage;           // Spring-managed page object

    @Given("I am on the login page")
    public void iAmOnLoginPage() {
        loginPage.open();
    }
}
```

### 110.3 Spring-managed WebDriver bean

```java
@Configuration
public class WebDriverConfig {

    @Bean
    @ScenarioScope                         // new instance per Cucumber scenario
    public WebDriver webDriver() {
        return new ChromeDriver(new ChromeOptions().addArguments("--headless=new"));
    }
}
```

`@ScenarioScope` (from `cucumber-spring`) creates one bean per scenario, equivalent to PicoContainer's per-scenario injection.

---

## 111. Soft Assertions in Cucumber

Use `SoftAssert` (TestNG) inside a step definition to collect multiple failures and report them all at the end of the step.

```java
import org.testng.asserts.SoftAssert;

public class LoginPageAssertSteps {

    private final TestContext ctx;
    public LoginPageAssertSteps(TestContext ctx) { this.ctx = ctx; }

    @Then("the login page should have all required elements")
    public void loginPageShouldHaveAllRequiredElements() {
        SoftAssert soft = new SoftAssert();

        soft.assertTrue(
            ctx.driver.findElement(By.id("username")).isDisplayed(),
            "Username field should be visible");

        soft.assertTrue(
            ctx.driver.findElement(By.id("password")).isDisplayed(),
            "Password field should be visible");

        soft.assertEquals(
            ctx.driver.getTitle(), "The Internet",
            "Page title should be 'The Internet'");

        soft.assertTrue(
            ctx.driver.findElement(By.cssSelector("button.radius")).isEnabled(),
            "Login button should be enabled");

        soft.assertAll();   // reports ALL failures at once
    }
}
```

**Wrapping SoftAssert in a reusable helper:**

```java
public class SoftAssertStep {
    private SoftAssert soft = new SoftAssert();

    public void check(boolean condition, String message) {
        soft.assertTrue(condition, message);
    }

    public void flush() {
        soft.assertAll();
        soft = new SoftAssert();    // reset for the next step
    }
}
```

---

## 112. World Object Pattern

The **World** pattern holds per-scenario state in a single object, similar to PicoContainer's `TestContext` but without a DI library. Each step definition class extends or composes the World.

### 112.1 World class

```java
// A plain Java class — no framework required
public class World {
    public WebDriver  driver;
    public Scenario   scenario;
    public String     lastFlashMessage;
    public String     currentUrl;

    // Factory helper
    public WebDriverWait wait(int seconds) {
        return new WebDriverWait(driver, Duration.ofSeconds(seconds));
    }
}
```

### 112.2 Sharing via PicoContainer (recommended)

Inject `World` through the constructor — same mechanism as `TestContext` (§94):

```java
public class LoginSteps {
    private final World world;
    public LoginSteps(World world) { this.world = world; }

    @Given("I open the login page")
    public void iOpenLoginPage() {
        world.driver.get("https://the-internet.herokuapp.com/login");
    }
}
```

### 112.3 Difference between World and TestContext

| | `TestContext` | `World` |
|--|--------------|---------|
| Name convention | Explicit, project-specific | Generic Cucumber term |
| Contents | WebDriver, page objects, Scenario | WebDriver, test data, helper methods |
| DI mechanism | PicoContainer or Spring | PicoContainer or Spring |
| Scope | One per scenario | One per scenario |

Both approaches are equivalent. Use `World` when following community Cucumber naming conventions; use `TestContext` when the name better communicates intent to your team.

---

## 113. Cucumber Best Practices and Anti-patterns

### 113.1 Write scenarios in business language

```gherkin
# BAD — implementation detail
When I click the button with id "file-submit"
Then the element with class "uploaded-files" shows "sample.txt"

# GOOD — business intent
When I upload the file "sample.txt"
Then the confirmation should show "sample.txt"
```

### 113.2 Keep scenarios independent

Each scenario must pass in isolation without depending on a previous scenario's side effects. Use `Background` or `@Before` hooks to establish pre-conditions.

```java
// BAD — shared static state across scenarios
public class LoginSteps {
    static WebDriver driver;    // ❌ shared across all scenarios
}

// GOOD — per-scenario state via TestContext / PicoContainer
public class LoginSteps {
    private final TestContext ctx;
    public LoginSteps(TestContext ctx) { this.ctx = ctx; }  // ✅
}
```

### 113.3 Avoid UI detail in Gherkin

```gherkin
# BAD — ties the scenario to a CSS class
Then the element ".flash.success" should be visible

# GOOD — business-readable outcome
Then I should see a success message
```

### 113.4 One behaviour per scenario

```gherkin
# BAD — multiple behaviours crammed together
Scenario: Login, add to cart, checkout and logout

# GOOD — each scenario tests one thing
Scenario: Valid login redirects to secure area
Scenario: Logged-in user can add an item to the cart
Scenario: Cart items persist after page refresh
```

### 113.5 Common anti-patterns table

| Anti-pattern | Problem | Fix |
|-------------|---------|-----|
| Sharing `WebDriver` via static field | Thread-unsafe; scenarios affect each other | Use PicoContainer / `TestContext` |
| Asserting in `@After` hooks | Failure hides real cause; always runs | Assert in `@Then` steps only |
| Overly long feature files (50+ scenarios) | Slow, hard to maintain | Split by business domain |
| Reusing steps with unrelated logic | Hidden coupling | Write dedicated steps for each context |
| Sleeping with `Thread.sleep()` in steps | Brittle timing | Use `WebDriverWait` / `ExpectedConditions` |
| Test data hard-coded in feature files | Breaks when data changes | Use `Scenario Outline` + external data, or API setup |

---

## 114. Cucumber CI/CD Integration

### 114.1 GitHub Actions workflow

```yaml
# .github/workflows/cucumber.yml
name: Cucumber BDD Tests
on:
  push:
    branches: [main]
  pull_request:

jobs:
  test:
    runs-on: ubuntu-latest
    steps:
      - uses: actions/checkout@v4

      - uses: actions/setup-java@v4
        with:
          distribution: temurin
          java-version: 17
          cache: maven

      - name: Run smoke tests headless
        run: mvn -B test -Dcucumber.filter.tags="@smoke" -Dheadless=true

      - name: Upload Cucumber HTML report
        if: always()
        uses: actions/upload-artifact@v4
        with:
          name: cucumber-report
          path: target/cucumber-reports/

      - name: Re-run failed scenarios
        if: failure()
        run: mvn -B test -Dcucumber.features="@target/rerun.txt" -Dheadless=true
```

### 114.2 Jenkins pipeline

```groovy
pipeline {
    agent any
    stages {
        stage('Test') {
            steps {
                sh 'mvn clean test -Dcucumber.filter.tags="@regression" -Dheadless=true'
            }
            post {
                always {
                    cucumber fileIncludePattern: '**/cucumber.json',
                             jsonReportDirectory: 'target/cucumber-reports'
                    archiveArtifacts artifacts: 'target/cucumber-reports/**'
                }
            }
        }
    }
}
```

Install the **Cucumber Reports** Jenkins plugin to get rich HTML reports from the JSON output.

### 114.3 Maven Surefire configuration for Cucumber

```xml
<plugin>
    <groupId>org.apache.maven.plugins</groupId>
    <artifactId>maven-surefire-plugin</artifactId>
    <version>3.5.2</version>
    <configuration>
        <suiteXmlFiles>
            <suiteXmlFile>testng.xml</suiteXmlFile>
        </suiteXmlFiles>
        <systemPropertyVariables>
            <cucumber.filter.tags>${cucumberTags}</cucumber.filter.tags>
            <browser>${browser}</browser>
            <headless>${headless}</headless>
        </systemPropertyVariables>
    </configuration>
</plugin>
```

Defaults in `<properties>`:
```xml
<cucumberTags>@smoke</cucumberTags>
<browser>chrome</browser>
<headless>false</headless>
```

Run:
```bash
mvn test -DcucumberTags="@regression and not @wip" -Dheadless=true
```

---

## Practice checklist (sections 100 – 114)

- [ ] Use optional text `(s)` in a Cucumber Expression and verify it matches both singular and plural.
- [ ] Use alternation `flight/car` in a step and verify it matches both options.
- [ ] Write a step using a regular expression with a named capture group `(?<name>\w+)`.
- [ ] Add a Doc String to a step and read its content and content type.
- [ ] Create a `@DocStringType` that parses a JSON doc string into a `JsonNode`.
- [ ] Create a `@DataTableType` that maps table rows to a domain record class.
- [ ] Write a `Scenario Outline` with two tagged `Examples` blocks; run only one block by tag.
- [ ] Verify that `scenario.getSourceTagNames()` returns all tags from both the feature and the scenario.
- [ ] Attach a screenshot and a log message to the report using `scenario.attach()` and `scenario.log()`.
- [ ] Configure the `@rerun` plugin; force a failure; then re-run only the failed scenario.
- [ ] Generate step snippets for an undefined step using `--dry-run --snippets camelcase`.
- [ ] Mark an unimplemented step with `PendingException` and verify the scenario reports as `PENDING`.
- [ ] Move all Cucumber configuration from `@CucumberOptions` into `cucumber.properties`.
- [ ] Override `cucumber.filter.tags` from the Maven command line.
- [ ] Add `cucumber-spring` to `pom.xml`; create a `@CucumberContextConfiguration` class with `@SpringBootTest`.
- [ ] Inject a Spring-managed `WebDriver` bean using `@ScenarioScope` into a step definition.
- [ ] Add `SoftAssert` to a `@Then` step that checks three page elements; verify all failures are reported.
- [ ] Create a `World` class and share it across two step definition classes via PicoContainer.
- [ ] Identify and fix three anti-patterns from §113.5 in an existing test suite.
- [ ] Write a GitHub Actions workflow that runs `@smoke` tests on `push` and re-runs failures automatically.
- [ ] Configure Jenkins to publish Cucumber JSON reports using the Cucumber Reports plugin.
