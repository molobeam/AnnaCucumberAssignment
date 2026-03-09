package utils;

public class ScenarioContext {
        private static ThreadLocal<String> password = new ThreadLocal<>();

        public static void setPassword(String pass) {
            password.set(pass);
        }

        public static String getPassword() {
            return password.get();
        }

        public static void clear() {
            password.remove();
        }
}
