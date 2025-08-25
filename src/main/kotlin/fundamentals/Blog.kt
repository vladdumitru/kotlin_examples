package fundamentals

class Comment(
    val userId: Int,
    val message: String
)

fun main() {
    val comments: List<Comment> =
        listOf(
            Comment(5241, "Nice code"), Comment(6624, "Like it"),
            Comment(5224, "What's going on?"), Comment(9001, "Check out my website"),
            Comment(8818, "Hello everyone,:)"))

    val blockedUserIds: Set<Int> = setOf(5224, 9001)

    val userIdToRelation: Map<Int, String> = mapOf(5241 to "Friend", 6624 to "Work Colleague")


    for (comment in comments) {
        if (!blockedUserIds.contains(comment.userId)) {
            // val relation = if (comment.userId in userIdToRelation) userIdToRelation[comment.userId] else "unknown";
            val relation = userIdToRelation[comment.userId] ?: "unknown"
            // println("Comment {" + comment.message + "} from {" + relation + "}")
            println("Comment ${comment.message} from $relation")
        }
    }
}