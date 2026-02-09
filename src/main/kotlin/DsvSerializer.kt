import kotlin.reflect.full.findAnnotation
import kotlin.reflect.full.memberProperties

object DsvSerializer {
    fun <T> Serialization(obj : T, delimiter : String = "|") : String {
        val properties = obj!!::class.memberProperties

        val builderNames = StringBuilder()
        for(prop in properties) {
            val ignore = prop.getter.findAnnotation<DsvIgnore>()
            if (ignore != null) {
                continue
            }

            val name = prop.name
            builderNames.append("$name$delimiter")
        }

        val builderValues = StringBuilder()
        for(prop in properties) {
            val ignore = prop.getter.findAnnotation<DsvIgnore>()
            if (ignore != null) {
                continue
            }

            val value = prop.getter.call(obj)!!
            builderValues.append("$value$delimiter")
        }

        val result = "$builderNames\n$builderValues"
        return result
    }
}