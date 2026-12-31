package seleniumtopics;

import org.openqa.selenium.By;
import org.openqa.selenium.Proxy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

/*
   - Proxy Settings in Selenium
   - A proxy server acts as an intermediary between the browser and the internet.
   - Use cases: corporate network proxy, traffic interception for API mocking,
     network logging, or bypassing geo-restrictions in tests.

   - Selenium's Proxy class:
        proxy.setHttpProxy(host:port)      Route HTTP traffic through this proxy
        proxy.setSslProxy(host:port)       Route HTTPS traffic through this proxy
        proxy.setNoProxy(hosts)            Comma-separated hosts to bypass proxy
        proxy.setProxyType(MANUAL)         MANUAL = explicit proxy config
        proxy.setAutodetect(true)          Use browser's auto-detect
        proxy.setProxyAutoconfigUrl(url)   PAC file URL

   - ProxyType values:
        DIRECT       — No proxy; direct internet connection
        MANUAL       — Explicitly configured proxy
        AUTODETECT   — Browser auto-detects proxy
        SYSTEM       — Use the OS system proxy settings
        PAC          — Use a Proxy Auto-Config (PAC) file

   - NOTE: To actually test with a proxy you need a running proxy server
     (e.g. BrowserMob Proxy, Squid, Charles Proxy).
     This file shows the full setup code — run it against your proxy host/port.

   - Interview Questions:
        Q: How do you configure a proxy in Selenium?
        A: Create a Proxy object, set setHttpProxy() / setSslProxy() with host:port,
           attach it to ChromeOptions via options.setProxy(proxy), then create
           ChromeDriver with those options.

        Q: What is the Proxy class in Selenium?
        A: org.openqa.selenium.Proxy is a class that holds proxy configuration.
           It is passed to browser options before creating the WebDriver.

        Q: How do you bypass the proxy for specific hosts?
        A: proxy.setNoProxy("localhost,127.0.0.1,internal.company.com")

        Q: What is a PAC file proxy?
        A: A Proxy Auto-Config (PAC) file is a JavaScript file that tells the
           browser which proxy to use for each URL.
 */
public class Selenium_32_Proxy {

    public static void main(String[] args) {

        System.out.println("=== Proxy Settings Demo ===\n");

        // ══════════════════════════════════════════════════════════
        //  1. MANUAL Proxy — HTTP and SSL proxy
        // ══════════════════════════════════════════════════════════
        System.out.println("--- 1. Manual HTTP/SSL Proxy Setup ---");

        Proxy manualProxy = new Proxy();
        manualProxy.setProxyType(Proxy.ProxyType.MANUAL);

        // Replace with your actual proxy host and port
        String proxyHost = "proxy.example.com";
        int    proxyPort = 8080;

        manualProxy.setHttpProxy(proxyHost + ":" + proxyPort);
        manualProxy.setSslProxy(proxyHost  + ":" + proxyPort);
        manualProxy.setNoProxy("localhost,127.0.0.1,the-internet.herokuapp.com");

        ChromeOptions manualOptions = new ChromeOptions();
        manualOptions.setProxy(manualProxy);
        manualOptions.addArguments("--headless=new", "--no-sandbox");

        System.out.println("HTTP proxy  : " + manualProxy.getHttpProxy());
        System.out.println("SSL proxy   : " + manualProxy.getSslProxy());
        System.out.println("No proxy    : " + manualProxy.getNoProxy());
        System.out.println("Proxy type  : " + manualProxy.getProxyType());

        // Uncomment the lines below when a real proxy server is available:
        // WebDriver proxyDriver = new ChromeDriver(manualOptions);
        // proxyDriver.get("https://the-internet.herokuapp.com/");
        // System.out.println("Title via proxy: " + proxyDriver.getTitle());
        // proxyDriver.quit();
        System.out.println("(Proxy driver creation skipped — requires a running proxy server)\n");

        // ══════════════════════════════════════════════════════════
        //  2. DIRECT Proxy — no proxy at all
        // ══════════════════════════════════════════════════════════
        System.out.println("--- 2. DIRECT (no proxy) ---");

        Proxy directProxy = new Proxy();
        directProxy.setProxyType(Proxy.ProxyType.DIRECT);

        ChromeOptions directOptions = new ChromeOptions();
        directOptions.setProxy(directProxy);
        directOptions.addArguments("--headless=new", "--no-sandbox");

        WebDriver driver = new ChromeDriver(directOptions);
        driver.get("https://the-internet.herokuapp.com/");
        System.out.println("Title (DIRECT proxy): " + driver.getTitle());
        driver.quit();

        // ══════════════════════════════════════════════════════════
        //  3. SYSTEM Proxy — use OS proxy settings
        // ══════════════════════════════════════════════════════════
        System.out.println("\n--- 3. SYSTEM proxy (uses OS proxy settings) ---");

        Proxy systemProxy = new Proxy();
        systemProxy.setProxyType(Proxy.ProxyType.SYSTEM);

        ChromeOptions sysOptions = new ChromeOptions();
        sysOptions.setProxy(systemProxy);
        System.out.println("System proxy configured. ProxyType: " + systemProxy.getProxyType());

        // ══════════════════════════════════════════════════════════
        //  4. AUTODETECT Proxy
        // ══════════════════════════════════════════════════════════
        System.out.println("\n--- 4. AUTODETECT proxy ---");

        Proxy autoProxy = new Proxy();
        autoProxy.setAutodetect(true);
        System.out.println("Autodetect proxy configured: " + autoProxy.isAutodetect());

        // ══════════════════════════════════════════════════════════
        //  5. PAC File Proxy
        // ══════════════════════════════════════════════════════════
        System.out.println("\n--- 5. PAC file proxy ---");

        Proxy pacProxy = new Proxy();
        pacProxy.setProxyType(Proxy.ProxyType.PAC);
        pacProxy.setProxyAutoconfigUrl("http://proxy.example.com/proxy.pac");

        System.out.println("PAC URL: " + pacProxy.getProxyAutoconfigUrl());
        System.out.println("\nAll proxy configurations demonstrated.");
    }
}
