package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

public class ProductFeatureTest {
    // grup test smoke saja
    @Test(groups = {"smoke"}, description = "smoke: Memuat homepage web LMS diBimbing")
    public void loadHomepage_LMS() { // method test smoke
        boolean homeLoaded = false; // placeholder (kondisi homeLoaded berhasil load)
        Assert.assertTrue(homeLoaded, "Homepage harus dapat dimuat"); // validasi
    }

    // grup test regression saja
    @Test(groups = {"regression"}, description = "regression: sidebar menu pada homepage memiliki 6 menu")
    public void sidebarHomepage_LMS() { // method test regression
        boolean homeLoaded = true; // placeholder (kondisi homeLoaded berhasil load)
        int sidebarMenuCount = 6; // placeholder (menentukan jumlah sidebar menu)
        Assert.assertTrue(sidebarMenuCount == 6, "Sidebar harus memiliki 6 menu"); // validasi
    }

    // grup test smoke+regression
    @Test(groups = {"smoke", "regression"}, description = "smoke+regression: CTA utama di homepage terlihat & dapat di klik")
    public void ctaHomepage_LMS() { // method test smoke+regression
        boolean homeCta = true; // placeholder (kondisi CTA utama di homepage terlihat & dapat di klik)
        Assert.assertTrue(homeCta, "CTA utama di homepage harus terlihat & dapat di klik"); // validasi
    }
}