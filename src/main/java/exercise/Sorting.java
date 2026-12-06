package exercise;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import model.Post;
import model.User;

public class Sorting {

    /**
     * Returns a new List with the Post objects in the given list sorted by their
     * publishedAt date in ascending order (oldest first).
     *
     * This method does not modify the given list.
     *
     * @param posts list of posts to sort
     * @return a new list of posts sorted by their published date in ascending order
     */

    public static int partition(List<Post> posts, int low, int high) {
        int index = low;
        int index2 = low;

        while (index2 < high) {

            LocalDateTime post = Post.createTimeObject(posts.get(index));
            LocalDateTime pivot = Post.createTimeObject(posts.get(high));

            if (post.isBefore(pivot) || post.equals(pivot)) {

                Post one = posts.get(index);
                Post two = posts.get(index2);
                posts.set(index, two);
                posts.set(index2, one);

                index += 1;
            }
            index2 += 1;

        }
        Post one = posts.get(index);
        Post two = posts.get(high);
        posts.set(index, two);
        posts.set(high, one);

        return index;

    }

    public static void quickSort(List<Post> posts, int low, int high) {
        if (high == 0) {
            high = posts.size() - 1;
        }

        if (low < high) {
            int pivot = partition(posts, low, high);
            quickSort(posts, low, pivot - 1);
            quickSort(posts, pivot + 1, high);
        }
    }

    public static List<Post> sortPostsByPublishedDate(List<Post> posts) {
        /*
         * The purpose of this exercise is to implement the sorting logic yourself.
         * Therefore, you are not allowed to use existing implementations of sorting
         * algorithms.
         *
         * Note that the `publishedAt` values can be compared by using the
         * alphabetical ordering of the string values. You can also convert the string
         * values to other data types, for example, to objects in the java.time package.
         */

        List<Post> postsArray = new ArrayList<>(posts);

        // https://www.w3schools.com/dsa/dsa_algo_quicksort.php
        quickSort(postsArray, 0, 0);

        return postsArray; // TODO: return a new list with the posts sorted
    }

    /**
     * Returns a new list with the given users sorted by their registration date in
     * ascending order (oldest first).
     *
     * This method does not modify the given list.
     *
     * @param users list of users to sort
     * @return a new list of users sorted by their registration date
     */
    public static List<User> sortUsersByRegistrationDate(List<User> users) {
        /*
         * Note that each User can have different data types for `registeredAt` field:
         * - numeric (seconds since epoch), for example "1632225600"
         * - string (ISO 8601), for example "2021-09-21T12:00:00Z"
         *
         * This time a simple alphabetical ordering of the string values is not enough.
         */

        List<User> usersSorted = new ArrayList<>(users);

        return usersSorted.stream()
                .sorted((userA, userB) -> Long.compare(User.createTimeObject(userA),
                        User.createTimeObject(userB)))
                .toList();

        // TODO: You are allowed to use existing implementations.
    }
}
