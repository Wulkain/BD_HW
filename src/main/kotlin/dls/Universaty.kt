package dls

import org.bson.Document
import org.bson.types.ObjectId

// Класс для сохранения в MongoDB (с id)
data class University(
    val id: ObjectId = ObjectId(),
    val name: String,
    val alphaTwoCode: String,
    val stateProvince: String?,
    val domains: List<String>,
    val webPages: List<String>,
    val country: String
) {
    // Конструктор для преобразования из Document
    constructor(doc: Document) : this(
        id = doc.getObjectId("_id"),
        name = doc.getString("name"),
        alphaTwoCode = doc.getString("alphaTwoCode"),
        stateProvince = doc.getString("stateProvince"),
        domains = doc.getList("domains", String::class.java) ?: emptyList(),
        webPages = doc.getList("webPages", String::class.java) ?: emptyList(),
        country = doc.getString("country")
    )

    // Преобразование в Document для сохранения
    fun toDocument(): Document = Document()
        .append("_id", id)
        .append("name", name)
        .append("alphaTwoCode", alphaTwoCode)
        .append("stateProvince", stateProvince)
        .append("domains", domains)
        .append("webPages", webPages)
        .append("country", country)
}