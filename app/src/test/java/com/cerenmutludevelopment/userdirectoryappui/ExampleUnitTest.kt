/**
 * Örnek Unit Test Sınıfı - Yerel birim testleri
 * 
 * Bu sınıf şu işlevleri sağlar:
 * - Geliştirme makinesinde (host) çalışan yerel testler
 * - JUnit framework kullanarak test metodları
 * - Basit matematiksel işlemlerin doğruluğunu test etme
 * - Unit test yazımı için örnek şablon
 * 
 * Bu testler Android cihaz veya emülatör gerektirmez
 * 
 * @author Ceren Mutlu Development
 * @version 1.0
 * @see [Android Test Dokümantasyonu](http://d.android.com/tools/testing)
 */
package com.cerenmutludevelopment.userdirectoryappui

// JUnit test framework importları
import org.junit.Test
import org.junit.Assert.*

/**
 * Örnek unit test sınıfı
 * Basit matematiksel işlemleri test eder
 * JUnit framework kullanarak yerel makinede çalışır
 */
class ExampleUnitTest {
    
    /**
     * Toplama işleminin doğruluğunu test eden metod
     * 
     * Bu test şu işlemleri yapar:
     * - 2 + 2 işleminin sonucunu hesaplar
     * - Sonucun 4 olduğunu doğrular
     * - assertEquals kullanarak beklenen ve gerçek değeri karşılaştırır
     */
    @Test
    fun addition_isCorrect() {
        // 2 + 2 işleminin sonucunun 4 olduğunu doğrula
        assertEquals(4, 2 + 2)
    }
}