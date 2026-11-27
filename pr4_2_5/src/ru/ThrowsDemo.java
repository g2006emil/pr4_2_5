
package ru;

public class ThrowsDemo {

    public void getDetails(String key) {

        try {

            if (key == null) {

                throw new NullPointerException(
                        "null key in getDetails"
                );
            }

            System.out.println("Key: " + key);

        } catch (NullPointerException e) {

            System.out.println(
                    "Ошибка: " + e.getMessage()
            );
        }
    }
}
