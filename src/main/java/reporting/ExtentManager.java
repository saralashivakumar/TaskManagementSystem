package reporting;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentManager {
	private static ExtentReports extent;
    public static ExtentReports getReporter() {
    	if (extent == null) {
        // 📁 Report Path
    		String path = System.getProperty("user.dir") + "/reports/ExtentReport.html";

        ExtentSparkReporter reporter = new ExtentSparkReporter(path);

        // 🔥 Report Info
        reporter.config().setDocumentTitle("Cucumber-Automation-SeleniumReport");
        reporter.config().setReportName("Market Place Regression Test scenarios");
        reporter.config().setTheme(Theme.DARK);
        reporter.config().setTimeStampFormat("MMM dd, yyyy hh:mm:ss a");

        // ═══════════════════════════════════════════════════════════
        // 🎨 MULTI-THEME COLORFUL CSS
        // ═══════════════════════════════════════════════════════════
        reporter.config().setCss(

            // ── CSS VARIABLES (default: Cosmic Blue theme) ──────────
            ":root {" +
            "   --bg-start: #0d0d1a;" +
            "   --bg-end: #1a1a35;" +
            "   --nav-start: #07071a;" +
            "   --nav-end: #12122e;" +
            "   --accent1: #4f8ef7;" +
            "   --accent2: #a66efa;" +
            "   --accent-glow: rgba(79,142,247,0.35);" +
            "   --card-start: #16213e;" +
            "   --card-end: #0f3460;" +
            "   --text-main: #e8eeff;" +
            "   --text-muted: #8899cc;" +
            "   --border-col: rgba(79,142,247,0.25);" +
            "   --pass-col: #22d3a0;" +
            "   --fail-col: #f75f5f;" +
            "   --skip-col: #f7a84f;" +
            "   --sidebar-link: #7eb8fa;" +
            "} " +

            // ── BASE / BODY ─────────────────────────────────────────
            "body { " +
            "   background: linear-gradient(135deg, var(--bg-start) 0%, var(--bg-end) 100%) !important; " +
            "   font-family: 'Exo 2', 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif !important; " +
            "   color: var(--text-main) !important; " +
            "   transition: background 0.6s ease, color 0.4s ease !important; " +
            "} " +

            // ── NAVBAR ──────────────────────────────────────────────
            ".navbar { " +
            "   background: linear-gradient(90deg, var(--nav-start), var(--nav-end)) !important; " +
            "   border-bottom: 2px solid var(--accent1) !important; " +
            "   box-shadow: 0 4px 24px var(--accent-glow) !important; " +
            "   transition: all 0.5s ease !important; " +
            "} " +
            ".brand-logo { " +
            "   font-size: 18px !important; font-weight: 800 !important; " +
            "   background: linear-gradient(90deg, var(--accent1), var(--accent2)) !important; " +
            "   -webkit-background-clip: text !important; -webkit-text-fill-color: transparent !important; " +
            "} " +

            // ── SIDEBAR ─────────────────────────────────────────────
            ".nav-wrapper { " +
            "   background: linear-gradient(180deg, var(--nav-start), var(--nav-end)) !important; " +
            "   border-right: 2px solid var(--accent1) !important; " +
            "   box-shadow: 4px 0 24px rgba(0,0,0,0.5) !important; " +
            "   transition: all 0.5s ease !important; " +
            "} " +
            ".side-nav { background-color: transparent !important; } " +
            ".side-nav a { " +
            "   font-size: 14px !important; font-weight: 600 !important; " +
            "   color: var(--sidebar-link) !important; " +
            "   padding: 12px 20px !important; margin: 5px 10px !important; " +
            "   border-radius: 10px !important; " +
            "   transition: all 0.3s ease !important; " +
            "} " +
            ".side-nav a:hover { " +
            "   background: linear-gradient(90deg, var(--accent1), var(--accent2)) !important; " +
            "   color: #fff !important; " +
            "   transform: translateX(6px) !important; " +
            "   box-shadow: 0 4px 18px var(--accent-glow) !important; " +
            "} " +
            ".side-nav i { color: var(--sidebar-link) !important; font-size: 18px !important; } " +

            // ── CARDS ────────────────────────────────────────────────
            ".card { " +
            "   background: linear-gradient(135deg, var(--card-start), var(--card-end)) !important; " +
            "   border-radius: 18px !important; " +
            "   box-shadow: 0 8px 32px rgba(0,0,0,0.45) !important; " +
            "   border: 1px solid var(--border-col) !important; " +
            "   transition: all 0.4s ease !important; " +
            "   animation: cardFadeIn 0.6s ease-out !important; " +
            "} " +
            ".card:hover { " +
            "   transform: translateY(-6px) !important; " +
            "   box-shadow: 0 14px 44px var(--accent-glow) !important; " +
            "   border-color: var(--accent1) !important; " +
            "} " +

            // ── CHART BOX ────────────────────────────────────────────
            ".chart-box { " +
            "   background: rgba(0,0,0,0.3) !important; " +
            "   border-radius: 14px !important; padding: 25px !important; " +
            "   border: 1px solid var(--border-col) !important; " +
            "} " +

            // ── STATUS BADGES ────────────────────────────────────────
            ".badge-success { " +
            "   background: linear-gradient(135deg, var(--pass-col), #12a07a) !important; " +
            "   color: #fff !important; padding: 6px 16px !important; " +
            "   border-radius: 20px !important; font-weight: 700 !important; " +
            "   box-shadow: 0 4px 14px rgba(34,211,160,0.35) !important; " +
            "} " +
            ".badge-danger { " +
            "   background: linear-gradient(135deg, var(--fail-col), #c83030) !important; " +
            "   color: #fff !important; padding: 6px 16px !important; " +
            "   border-radius: 20px !important; font-weight: 700 !important; " +
            "   box-shadow: 0 4px 14px rgba(247,95,95,0.35) !important; " +
            "} " +
            ".badge-warning { " +
            "   background: linear-gradient(135deg, var(--skip-col), #e07800) !important; " +
            "   color: #fff !important; padding: 6px 16px !important; " +
            "   border-radius: 20px !important; font-weight: 700 !important; " +
            "   box-shadow: 0 4px 14px rgba(247,168,79,0.35) !important; " +
            "} " +
            ".badge-info { " +
            "   background: linear-gradient(135deg, var(--accent2), var(--accent1)) !important; " +
            "   color: #fff !important; padding: 6px 16px !important; " +
            "   border-radius: 20px !important; font-weight: 700 !important; " +
            "   box-shadow: 0 4px 14px var(--accent-glow) !important; " +
            "} " +

            // ── TEST NAMES ───────────────────────────────────────────
            ".test-name { " +
            "   font-size: 16px !important; font-weight: 700 !important; " +
            "   color: var(--text-main) !important; " +
            "} " +

            // ── STEP STYLES ──────────────────────────────────────────
            ".step { " +
            "   padding: 12px 16px !important; margin: 8px 0 !important; " +
            "   border-radius: 10px !important; border-left: 4px solid !important; " +
            "   transition: all 0.3s ease !important; " +
            "} " +
            ".step.passed { " +
            "   background: linear-gradient(90deg, rgba(34,211,160,0.12), rgba(34,211,160,0.04)) !important; " +
            "   border-left-color: var(--pass-col) !important; color: var(--pass-col) !important; " +
            "} " +
            ".step.failed { " +
            "   background: linear-gradient(90deg, rgba(247,95,95,0.12), rgba(247,95,95,0.04)) !important; " +
            "   border-left-color: var(--fail-col) !important; color: var(--fail-col) !important; " +
            "} " +
            ".step.skipped { " +
            "   background: linear-gradient(90deg, rgba(247,168,79,0.12), rgba(247,168,79,0.04)) !important; " +
            "   border-left-color: var(--skip-col) !important; color: var(--skip-col) !important; " +
            "} " +

            // ── TABLES ───────────────────────────────────────────────
            "table { " +
            "   border-radius: 14px !important; overflow: hidden !important; " +
            "   background: rgba(0,0,0,0.3) !important; " +
            "   border: 1px solid var(--border-col) !important; " +
            "} " +
            "thead { background: linear-gradient(90deg, var(--accent1), var(--accent2)) !important; } " +
            "thead th { color: #fff !important; font-weight: 700 !important; padding: 14px !important; } " +
            "tbody tr { border-bottom: 1px solid var(--border-col) !important; transition: all 0.3s ease !important; } " +
            "tbody tr:hover { background: rgba(255,255,255,0.06) !important; transform: scale(1.01) !important; } " +
            "tbody td { color: var(--text-main) !important; } " +

            // ── SCROLLBAR ────────────────────────────────────────────
            "::-webkit-scrollbar { width: 10px !important; height: 10px !important; } " +
            "::-webkit-scrollbar-track { background: var(--bg-start) !important; } " +
            "::-webkit-scrollbar-thumb { " +
            "   background: linear-gradient(180deg, var(--accent1), var(--accent2)) !important; " +
            "   border-radius: 10px !important; " +
            "} " +
            "::-webkit-scrollbar-thumb:hover { " +
            "   background: linear-gradient(180deg, var(--accent2), var(--accent1)) !important; " +
            "} " +

            // ── TAGS ─────────────────────────────────────────────────
            ".tag { " +
            "   background: linear-gradient(135deg, var(--accent1), var(--accent2)) !important; " +
            "   color: #fff !important; padding: 4px 14px !important; " +
            "   border-radius: 16px !important; font-size: 12px !important; font-weight: 700 !important; " +
            "   box-shadow: 0 2px 10px var(--accent-glow) !important; " +
            "} " +

            // ── TIMESTAMPS / MUTED TEXT ──────────────────────────────
            ".timestamp { color: var(--text-muted) !important; font-size: 12px !important; font-style: italic !important; } " +
            ".category-label { " +
            "   font-size: 14px !important; font-weight: 700 !important; " +
            "   color: var(--accent1) !important; text-transform: uppercase !important; letter-spacing: 1.5px !important; " +
            "} " +

            // ── PROGRESS BARS ────────────────────────────────────────
            ".progress { background-color: rgba(255,255,255,0.1) !important; height: 10px !important; border-radius: 10px !important; overflow: hidden !important; } " +
            ".progress.determinate { " +
            "   background: linear-gradient(90deg, var(--pass-col), var(--accent1)) !important; border-radius: 10px !important; " +
            "} " +

            // ── NAVIGATION TABS ──────────────────────────────────────
            ".tabs { background: rgba(0,0,0,0.3) !important; border-bottom: 2px solid var(--accent1) !important; } " +
            ".tab a { color: var(--sidebar-link) !important; font-weight: 600 !important; transition: all 0.3s ease !important; } " +
            ".tab a:hover { background: rgba(255,255,255,0.06) !important; } " +
            ".tab a.active { background: linear-gradient(90deg, var(--accent1), var(--accent2)) !important; color: #fff !important; } " +

            // ── FEATURE / SCENARIO HEADERS ───────────────────────────
            ".feature-name { " +
            "   font-size: 18px !important; font-weight: 800 !important; color: var(--text-main) !important; " +
            "   padding: 14px !important; " +
            "   background: linear-gradient(90deg, rgba(255,255,255,0.06), transparent) !important; " +
            "   border-radius: 8px !important; border-left: 5px solid var(--accent1) !important; " +
            "} " +
            ".scenario-name { " +
            "   font-size: 15px !important; font-weight: 600 !important; color: var(--text-main) !important; " +
            "   padding: 10px !important; background: rgba(255,255,255,0.05) !important; " +
            "   border-radius: 8px !important; margin: 8px 0 !important; " +
            "} " +

            // ── GENERIC TEXT ─────────────────────────────────────────
            "p, span, li, label, h1, h2, h3, h4, h5, h6, td, th { " +
            "   color: var(--text-main) !important; " +
            "} " +

            // ── ANIMATIONS ───────────────────────────────────────────
            "@keyframes glowPulse { " +
            "   0%   { box-shadow: 0 0 6px var(--accent1); } " +
            "   50%  { box-shadow: 0 0 22px var(--accent2), 0 0 40px var(--accent1); } " +
            "   100% { box-shadow: 0 0 6px var(--accent1); } " +
            "} " +
            "@keyframes cardFadeIn { " +
            "   from { opacity: 0; transform: translateY(24px); } " +
            "   to   { opacity: 1; transform: translateY(0); } " +
            "} " +
            "@keyframes slideIn { " +
            "   from { opacity: 0; transform: translateX(20px); } " +
            "   to   { opacity: 1; transform: translateX(0); } " +
            "} " +

            // ── THEME SWITCHER PANEL ─────────────────────────────────
            "#themeSwitcher { " +
            "   position: fixed; top: 60px; right: 18px; z-index: 99999; " +
            "   display: flex; flex-direction: column; gap: 8px; " +
            "   background: rgba(0,0,0,0.75); backdrop-filter: blur(14px); " +
            "   border: 1px solid rgba(255,255,255,0.12); border-radius: 16px; " +
            "   padding: 12px 10px; " +
            "   box-shadow: 0 8px 32px rgba(0,0,0,0.5); " +
            "   animation: slideIn 0.5s ease-out; " +
            "} " +
            "#themeSwitcher label { " +
            "   color: #aaa !important; font-size: 10px !important; " +
            "   text-transform: uppercase !important; letter-spacing: 1px; " +
            "   text-align: center; margin-bottom: 4px; display:block; " +
            "} " +
            ".theme-btn { " +
            "   width: 44px; height: 44px; border-radius: 50%; border: 2.5px solid rgba(255,255,255,0.15); " +
            "   cursor: pointer; transition: all 0.3s ease; " +
            "   display: flex; align-items: center; justify-content: center; " +
            "   font-size: 20px; " +
            "   box-shadow: 0 4px 14px rgba(0,0,0,0.4); " +
            "} " +
            ".theme-btn:hover { transform: scale(1.18); border-color: #fff; } " +
            ".theme-btn.active { border: 3px solid #fff !important; transform: scale(1.14); } " +

            // ── REFRESH BUTTON ───────────────────────────────────────
            "#refreshBtn { " +
            "   position: fixed; top: 15px; right: 18px; z-index: 99999; " +
            "   padding: 10px 18px; border: none; border-radius: 25px; " +
            "   background: linear-gradient(135deg, #22d3a0, #0a9060); " +
            "   color: #fff; font-weight: 700; font-size: 16px; cursor: pointer; " +
            "   box-shadow: 0 4px 16px rgba(34,211,160,0.4); " +
            "   transition: transform 0.4s ease; " +
            "} " +
            "#refreshBtn:hover { transform: rotate(180deg); } "

        ); // end setCss

        // ═══════════════════════════════════════════════════════════
        // 🔘 JAVASCRIPT — 5-THEME COLOR SWITCHER + EXTRAS
        // ═══════════════════════════════════════════════════════════
        reporter.config().setJs(

            // ── Google Font Import ──────────────────────────────────
            "(function() {" +
            "   var link = document.createElement('link');" +
            "   link.rel = 'stylesheet';" +
            "   link.href = 'https://fonts.googleapis.com/css2?family=Exo+2:wght@400;600;700;800&display=swap';" +
            "   document.head.appendChild(link);" +
            "})();" +

            // ── 5 Theme Definitions ─────────────────────────────────
            "var THEMES = {" +
            "   cosmic: { label:'🌌', title:'Cosmic Blue'," +
            "       vars: {'--bg-start':'#0d0d1a','--bg-end':'#1a1a35','--nav-start':'#07071a','--nav-end':'#12122e'," +
            "           '--accent1':'#4f8ef7','--accent2':'#a66efa','--accent-glow':'rgba(79,142,247,0.35)'," +
            "           '--card-start':'#16213e','--card-end':'#0f3460','--text-main':'#e8eeff'," +
            "           '--text-muted':'#8899cc','--border-col':'rgba(79,142,247,0.25)','--sidebar-link':'#7eb8fa'}," +
            "       btn:'linear-gradient(135deg,#4f8ef7,#a66efa)' }," +
            "   matrix: { label:'🟩', title:'Matrix Green'," +
            "       vars: {'--bg-start':'#020c02','--bg-end':'#001a05','--nav-start':'#010901','--nav-end':'#00120a'," +
            "           '--accent1':'#00ff6a','--accent2':'#00e5b0','--accent-glow':'rgba(0,255,106,0.30)'," +
            "           '--card-start':'#031a07','--card-end':'#042b0d','--text-main':'#ccffe0'," +
            "           '--text-muted':'#4db87a','--border-col':'rgba(0,255,106,0.20)','--sidebar-link':'#00e07a'}," +
            "       btn:'linear-gradient(135deg,#00ff6a,#00e5b0)' }," +
            "   fire: { label:'🔥', title:'Sunset Fire'," +
            "       vars: {'--bg-start':'#1a0800','--bg-end':'#2d0f00','--nav-start':'#120500','--nav-end':'#1f0800'," +
            "           '--accent1':'#ff6b35','--accent2':'#ff3da6','--accent-glow':'rgba(255,107,53,0.35)'," +
            "           '--card-start':'#2a1100','--card-end':'#3d1a00','--text-main':'#fff0e0'," +
            "           '--text-muted':'#cc8855','--border-col':'rgba(255,107,53,0.22)','--sidebar-link':'#ff9060'}," +
            "       btn:'linear-gradient(135deg,#ff6b35,#ff3da6)' }," +
            "   aurora: { label:'🌈', title:'Aurora'," +
            "       vars: {'--bg-start':'#0a001a','--bg-end':'#001a1a','--nav-start':'#080015','--nav-end':'#001212'," +
            "           '--accent1':'#f700ff','--accent2':'#00fff7','--accent-glow':'rgba(247,0,255,0.28)'," +
            "           '--card-start':'#150020','--card-end':'#001f1f','--text-main':'#f5e0ff'," +
            "           '--text-muted':'#aa77cc','--border-col':'rgba(247,0,255,0.18)','--sidebar-link':'#cc66ff'}," +
            "       btn:'linear-gradient(135deg,#f700ff,#00fff7)' }," +
            "   gold: { label:'✨', title:'Golden Luxe'," +
            "       vars: {'--bg-start':'#0f0b00','--bg-end':'#1f1700','--nav-start':'#0a0700','--nav-end':'#170f00'," +
            "           '--accent1':'#ffd700','--accent2':'#ffaa00','--accent-glow':'rgba(255,215,0,0.30)'," +
            "           '--card-start':'#1e1500','--card-end':'#2d1e00','--text-main':'#fff8d0'," +
            "           '--text-muted':'#c9a84c','--border-col':'rgba(255,215,0,0.20)','--sidebar-link':'#ffc844'}," +
            "       btn:'linear-gradient(135deg,#ffd700,#ffaa00)' }" +
            "};" +

            // ── Apply Theme Function ────────────────────────────────
            "function applyTheme(name) {" +
            "   var t = THEMES[name]; if (!t) return;" +
            "   var root = document.documentElement;" +
            "   Object.keys(t.vars).forEach(function(k) { root.style.setProperty(k, t.vars[k]); });" +
            "   document.querySelectorAll('.theme-btn').forEach(function(b) { b.classList.remove('active'); });" +
            "   var activeBtn = document.getElementById('tbtn-' + name);" +
            "   if (activeBtn) activeBtn.classList.add('active');" +
            "   try { localStorage.setItem('extentTheme', name); } catch(e) {}" +
            "}" +

            // ── Build UI after page load ────────────────────────────
            "setTimeout(function() {" +

            // Refresh button
            "   var rb = document.createElement('button');" +
            "   rb.id = 'refreshBtn';" +
            "   rb.innerHTML = '🔄';" +
            "   rb.title = 'Refresh Report';" +
            "   rb.onclick = function() { location.reload(); };" +
            "   document.body.appendChild(rb);" +

            // Theme switcher panel
            "   var panel = document.createElement('div');" +
            "   panel.id = 'themeSwitcher';" +
            "   var lbl = document.createElement('label');" +
            "   lbl.innerText = 'THEME';" +
            "   panel.appendChild(lbl);" +

            "   Object.keys(THEMES).forEach(function(key) {" +
            "       var t = THEMES[key];" +
            "       var btn = document.createElement('div');" +
            "       btn.className = 'theme-btn';" +
            "       btn.id = 'tbtn-' + key;" +
            "       btn.innerHTML = t.label;" +
            "       btn.title = t.title;" +
            "       btn.style.background = t.btn;" +
            "       btn.onclick = function() { applyTheme(key); };" +
            "       panel.appendChild(btn);" +
            "   });" +
            "   document.body.appendChild(panel);" +

            // Restore saved theme or use default
            "   var saved = 'cosmic';" +
            "   try { saved = localStorage.getItem('extentTheme') || 'cosmic'; } catch(e) {}" +
            "   applyTheme(saved);" +

            // Sidebar tooltips
            "   var navLinks = document.querySelectorAll('.side-nav li a');" +
            "   var tips = ['Dashboard 📊','Tests 🧪','Categories 🏷️','Exceptions 🐛'];" +
            "   navLinks.forEach(function(a, i) { if (tips[i]) a.setAttribute('title', tips[i]); });" +

            // Auto-expand failed tests
            "   document.querySelectorAll('.test.failed').forEach(function(t) { t.classList.add('active'); });" +

            "}, 600);" +

            // Scroll card animation
            "window.addEventListener('scroll', function() {" +
            "   document.querySelectorAll('.card').forEach(function(c) {" +
            "       if (c.getBoundingClientRect().top < window.innerHeight - 80) {" +
            "           c.style.opacity = '1'; c.style.transform = 'translateY(0)';" +
            "       }" +
            "   });" +
            "});"

        ); // end setJs

        // 🚀 Report Object
        extent = new ExtentReports();
                extent.attachReporter(reporter);
               
        // 📌 System Info
        extent.setSystemInfo("Application",    "Market Place");
        extent.setSystemInfo("Module",         "Regression Testing");
        extent.setSystemInfo("Framework",      "Cucumber + Selenium");
        extent.setSystemInfo("Tester",         "QA Team");
        extent.setSystemInfo("Environment",    "QA");
        extent.setSystemInfo("Browser",        "Chrome");
        extent.setSystemInfo("OS",             System.getProperty("os.name"));
        extent.setSystemInfo("Java Version",   System.getProperty("java.version"));
        extent.setSystemInfo("Report Version", "v4.0.0");
    	}
        return extent;
    }
}