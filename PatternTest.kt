object PatternTest {
    @JvmStatic
    fun main(args: Array<String>) {
        check(Directory().bytes() == 0L)
        check(Directory(FileItem(5), Directory(FileItem(7))).bytes() == 12L)
        println("Tests passed")
    }
}
