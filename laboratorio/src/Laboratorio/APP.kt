package laboratorio

import kotlin.math.PI

// ---------------------- ACUARIO ----------------------
open class Acuario(largoParam: Int = 100, anchoParam: Int = 20, altoParam: Int = 40) {
    // propiedades (inicializadas desde los parámetros)
    open var largo: Int = largoParam
    open var ancho: Int = anchoParam
    open var alto: Int = altoParam

    // propiedad volumen con getter y setter (litros)
    open var volumen: Int
        get() = (ancho * alto * largo) / 1000
        set(valor) {
            // recalcula la altura para obtener el volumen pedido (en litros)
            alto = (valor * 1000) / (ancho * largo)
        }

    // forma y agua como propiedades re-calculadas
    open val forma: String = "rectángulo"
    open val agua: Double
        get() = volumen * 0.9 // 90% del volumen

    // bloques init (se ejecutan al crear el objeto)
    init {
        println("Inicializando acuario...")
    }
    init {
        println("Volumen inicial: ${volumen} l")
    }

    // constructor secundario (número de peces)
    constructor(numeroDePeces: Int) : this() {
        // 2000 cm^3 por pez + 10% extra
        val tanqueCm3 = numeroDePeces * 2000 * 1.1
        alto = (tanqueCm3 / (largo * ancho)).toInt()
    }

    // método para imprimir dimensiones y volumen
    open fun imprimirTamano() {
        println(forma)
        println("Ancho: $ancho cm | Largo: $largo cm | Alto: $alto cm")
        println("Volumen: $volumen l | Agua (90%): ${"%.1f".format(agua)} l")
    }
}

// Subclase: tanque cilíndrico (torre)
class TanqueTorre(override var alto: Int, var diametro: Int) :
    Acuario(largoParam = diametro, anchoParam = diametro, altoParam = alto) {

    override var volumen: Int
        // volumen cilíndrico = π * r^2 * alto  (cm^3 -> /1000 => litros)
        get() = (PI * (ancho / 2.0) * (largo / 2.0) * alto / 1000.0).toInt()
        set(valor) {
            // recalcula altura según volumen (litros -> cm^3)
            alto = ((valor * 1000.0) / (PI * (ancho / 2.0) * (largo / 2.0))).toInt()
        }

    override val forma: String = "cilindro"
    override val agua: Double
        get() = volumen * 0.8 // 80% del volumen útil para torre

    override fun imprimirTamano() {
        println(forma)
        println("Diámetro: $diametro cm | Alto: $alto cm")
        println("Volumen (cilíndrico): $volumen l | Agua (80%): ${"%.1f".format(agua)} l")
    }
}


// ---------------------- PECES (abstract + interfaz) ----------------------
// Clase abstracta Pez
abstract class Pez {
    abstract val color: String
}

// Interfaz que obliga a implementar comer()
interface AccionPez {
    fun comer()
}

// Tiburón: implementa Pez y AccionPez
class Tiburon : Pez(), AccionPez {
    override val color: String = "gris"
    override fun comer() {
        println("Tiburón: cazar y comer peces")
    }
}

// Pez payaso: implemente Pez y AccionPez
class PezPayaso : Pez(), AccionPez {
    override val color: String = "dorado"
    override fun comer() {
        println("Pez payaso: comer algas")
    }
}


// ---------------------- SMART HOME (codelab & desafío) ----------------------
open class SmartDevice(
    val name: String,
    val category: String
) {
    var deviceType: String = "unknown"
    var deviceStatus: String = "off"
    var deviceTurnOnCount: Int = 0

    fun turnOn() {
        deviceStatus = "on"
        deviceTurnOnCount++
        println("$name is now ON")
    }

    fun turnOff() {
        deviceStatus = "off"
        println("$name is now OFF")
    }

    fun printDeviceInfo() {
        println("Device name: $name, category: $category, type: $deviceType")
    }
}

class SmartTvDevice(name: String, category: String) : SmartDevice(name, category) {
    var volume: Int = 10
    var channelNumber: Int = 1

    init { deviceType = "Smart TV" }

    fun increaseVolume() {
        if (deviceStatus == "on" && volume < 100) {
            volume++; println("Volume increased to $volume")
        }
    }

    fun decreaseVolume() {
        if (deviceStatus == "on" && volume > 0) {
            volume--; println("Volume decreased to $volume")
        }
    }

    fun nextChannel() {
        if (deviceStatus == "on") {
            channelNumber++; println("Channel changed to $channelNumber")
        }
    }

    fun previousChannel() {
        if (deviceStatus == "on" && channelNumber > 1) {
            channelNumber--; println("Channel changed to $channelNumber")
        }
    }
}

class SmartLightDevice(name: String, category: String) : SmartDevice(name, category) {
    var brightness: Int = 50
    init { deviceType = "Smart Light" }

    fun increaseBrightness() {
        if (deviceStatus == "on" && brightness < 100) {
            brightness++; println("Brightness increased to $brightness")
        }
    }

    fun decreaseBrightness() {
        if (deviceStatus == "on" && brightness > 0) {
            brightness--; println("Brightness decreased to $brightness")
        }
    }
}

class SmartHome(val tv: SmartTvDevice, val light: SmartLightDevice) {
    fun turnOnTv() = tv.turnOn()
    fun turnOffTv() = tv.turnOff()
    fun turnOnLight() = light.turnOn()
    fun turnOffLight() = light.turnOff()

    fun decreaseTvVolume() = tv.decreaseVolume()
    fun changeTvChannelToPrevious() = tv.previousChannel()
    fun printSmartTvInfo() = tv.printDeviceInfo()
    fun printSmartLightInfo() = light.printDeviceInfo()
    fun decreaseLightBrightness() = light.decreaseBrightness()
}


// ---------------------- MAIN: demostración ----------------------
fun main() {
    println("=== ACUARIO ===")
    val acuario1 = Acuario()                  // por defecto
    acuario1.imprimirTamano()
    println()

    // Cambiar volumen usando setter (setea la altura según litros)
    acuario1.volumen = 70
    println("Después de setear volumen a 70 l:")
    acuario1.imprimirTamano()
    println()

    // Constructor secundario con número de peces
    val acuarioPeces = Acuario(numeroDePeces = 29)
    println("Acuario creado para 29 peces:")
    acuarioPeces.imprimirTamano()
    println()

    // Tanque torre (cilíndrico)
    val torre = TanqueTorre(alto = 45, diametro = 25)
    println("Tanque torre creado:")
    torre.imprimirTamano()
    println()

    println("=== PECES ===")
    val tiburon = Tiburon()
    val payaso = PezPayaso()
    println("Tiburón color: ${tiburon.color}")
    tiburon.comer()
    println("Pez payaso color: ${payaso.color}")
    payaso.comer()
    println()

    println("=== SMART HOME (DEMO) ===")
    val tv = SmartTvDevice("Samsung TV", "Entertainment")
    val lamp = SmartLightDevice("Philips Lamp", "Utility")
    val home = SmartHome(tv, lamp)

    // Encender y probar
    home.turnOnTv()
    home.printSmartTvInfo()
    home.decreaseTvVolume()
    home.changeTvChannelToPrevious()

    home.turnOnLight()
    home.printSmartLightInfo()
    home.decreaseLightBrightness()

    // Apagar todo
    home.turnOffTv()
    home.turnOffLight()
}
