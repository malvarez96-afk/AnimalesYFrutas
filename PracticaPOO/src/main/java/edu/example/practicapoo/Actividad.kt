package edu.example.practicapoo

interface Comestible {
    fun formaDeComer(): String
    fun caloriasAportadas(): Int
}

abstract class Animal(
    val nombre: String,
    val edad: Int,
    val peso: Double,
    val habitat: Habitat,
    val cuidador: Cuidador
){
    abstract fun hacerSonido()
    fun mostrarInfo(){
        println("*Informacion del Animal*")
        println("Nombre: $nombre")
        println("Edad: $edad anioos")
        println("Peso: $peso kg")
        println("Habitat: $habitat")
        println("Cuidador asignado: $cuidador")
    }
}

abstract class Fruta(
    val nombre : String,
    val color : String,
    val peso: Double,
    val nivelDulzura : Int,
    val origen : Origen,
    val informacionNutricional : InformacionNutricional
){
    abstract fun tipoSabor() : TipoSabor
}

enum class TipoSabor{DULCE, ACIDO, CITRICO, AMARGO}

class Leon(
    nombre: String,
    edad: Int,
    peso : Double,
    habitat: Habitat,
    cuidador: Cuidador
) : Animal(nombre, edad, peso, habitat, cuidador) {
    override fun hacerSonido() {
        println("Rugido: ROAAAARR")
    }
}

class Gallina(
    nombre: String,
    edad: Int,
    peso : Double,
    habitat: Habitat,
    cuidador: Cuidador
) : Animal(nombre, edad, peso, habitat, cuidador), Comestible{
    override fun hacerSonido() {
        println("Cacareo: PUCK PUCK PUCK")
    }

    override fun formaDeComer(): String {
        return "A la plancha, frito, en caldo, alitas, boneless"
    }

    override fun caloriasAportadas(): Int {
        return 160
    }
}

class Vaca(
    nombre: String,
    edad: Int,
    peso : Double,
    habitat: Habitat,
    cuidador: Cuidador
) : Animal(nombre, edad, peso, habitat, cuidador), Comestible {
    override fun hacerSonido() {
        println("Mugido: MUUUUUUUUUU")
    }

    override fun formaDeComer(): String {
        return "Asada, en caldo, en hamburguesa"
    }

    override fun caloriasAportadas(): Int {
        return 230
    }
}

class Manzana(
    nombre : String,
    color : String,
    peso: Double,
    nivelDulzura : Int,
    origen : Origen,
    informacionNutricional : InformacionNutricional
) : Fruta(nombre,color,peso,nivelDulzura,origen,informacionNutricional), Comestible {
    override fun tipoSabor()= TipoSabor.DULCE
    override fun formaDeComer() = "Ensalada, cocida, cruda"
    override fun caloriasAportadas() = 100
}

class Naranja(
    nombre : String,
    color : String,
    peso: Double,
    nivelDulzura : Int,
    origen : Origen,
    informacionNutricional : InformacionNutricional
) : Fruta(nombre,color,peso,nivelDulzura,origen,informacionNutricional), Comestible {
    override fun tipoSabor()= TipoSabor.CITRICO
    override fun formaDeComer() = "Cruda, en jugo"
    override fun caloriasAportadas() = 110
}

class Platano(
    nombre : String,
    color : String,
    peso: Double,
    nivelDulzura : Int,
    origen : Origen,
    informacionNutricional : InformacionNutricional
) : Fruta(nombre,color,peso,nivelDulzura,origen,informacionNutricional), Comestible {
    override fun tipoSabor()= TipoSabor.DULCE
    override fun formaDeComer() = "Crudo, en licuado, frito"
    override fun caloriasAportadas() = 150
}

data class Habitat(
    val tipo: String,
    val temperaturaPromedio: Double,
    val region: String
)

data class Cuidador(
    val nombre: String,
    val aniosExperiencia : Int,
    val especialidad : String
)

data class Origen(
    val pais: String,
    val region: String,
    val productor: String
)

data class InformacionNutricional(
    val calorias: Int,
    val azucar: Int,
    val fibra: Int,
    val proteinas: Int
)

fun main() {
    val sabana = Habitat("Sabana", 30.0, "Africa")
    val granja = Habitat("Granja", 22.0, "America")

    val Pepe = Cuidador("Jose Garcia", 10,"Zoologo")
    val Chuy = Cuidador("Jesus Chavez", 17, "Pollero")

    val MXPin = Origen("Mexico", "Centro","PinalSAdeCV")

    val ManVerde = InformacionNutricional(100,30, 140, 3)


    val leon = Leon("Leon", 5, 190.0, sabana,Pepe )
    val gallina = Gallina("Gallina", 2, 3.0, granja, Chuy)
    val manzana = Manzana("Manzana", "Roja", 0.2, 8, MXPin, ManVerde)

    val inventario = listOf(leon, gallina, manzana)

    for (item in inventario) {
        when (item) {
            is Animal -> {
                item.mostrarInfo()
                print("Sonido: ")
                item.hacerSonido()
            }
            is Fruta -> {
                println("Fruta: ${item.nombre}")
                println("Color: ${item.color}")
                println("Sabor: ${item.tipoSabor()}")
                println("Origen: ${item.origen}")
            }
        }


        if (item is Comestible) {
            println("Comestible: Si")
            println("Forma de comer: ${item.formaDeComer()}")
            println("Calorias: ${item.caloriasAportadas()}")
        } else {
            println("Comestible: No")
        }
        println()
    }
}



