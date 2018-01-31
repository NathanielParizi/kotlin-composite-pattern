interface Item { fun bytes(): Long }

class FileItem(private val size: Long) : Item {
    init { require(size >= 0) }
    override fun bytes() = size
}

class Directory(vararg items: Item) : Item {
    private val children = items.toList()
    override fun bytes(): Long = children.sumOf { it.bytes() }
}

fun main() {
    println(Directory(FileItem(5), Directory(FileItem(7))).bytes())
}
