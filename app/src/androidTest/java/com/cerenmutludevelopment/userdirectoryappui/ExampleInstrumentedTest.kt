/**
 * Örnek Instrumented Test Sınıfı - Android cihazında çalışan testler
 * 
 * Bu sınıf şu işlevleri sağlar:
 * - Android cihaz veya emülatörde çalışan testler
 * - AndroidJUnit4 test runner kullanarak test metodları
 * - Uygulama context'inin doğruluğunu test etme
 * - Instrumented test yazımı için örnek şablon
 * 
 * Bu testler gerçek Android ortamında çalışır ve cihaz/emülatör gerektirir
 * 
 * @author Ceren Mutlu Development
 * @version 1.0
 * @see [Android Test Dokümantasyonu](http://d.android.com/tools/testing)
 */
package com.cerenmutludevelopment.userdirectoryappui

// AndroidX Test kütüphanesi importları
import androidx.test.platform.app.InstrumentationRegistry
import androidx.test.ext.junit.runners.AndroidJUnit4

// JUnit test framework importları
import org.junit.Test
import org.junit.runner.RunWith
import org.junit.Assert.*

/**
 * Örnek instrumented test sınıfı
 * Android cihazında uygulama context'ini test eder
 * AndroidJUnit4 runner kullanarak Android ortamında çalışır
 */
@RunWith(AndroidJUnit4::class)
class ExampleInstrumentedTest {
    
    /**
     * Uygulama context'inin doğruluğunu test eden metod
     * 
     * Bu test şu işlemleri yapar:
     * - InstrumentationRegistry'den target context'i alır
     * - Context'in package name'inin doğru olduğunu kontrol eder
     * - assertEquals kullanarak beklenen ve gerçek package name'i karşılaştırır
     */
    @Test
    fun useAppContext() {
        // Test edilen uygulamanın context'ini al
        val appContext = InstrumentationRegistry.getInstrumentation().targetContext
        // Package name'inin doğru olduğunu kontrol et
        assertEquals("com.cerenmutludevelopment.userdirectoryappui", appContext.packageName)
    }
}