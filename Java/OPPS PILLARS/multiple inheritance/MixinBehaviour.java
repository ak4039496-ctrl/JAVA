public class MixinBehaviour {
    interface Named {
        String name();

        default String hello() {
            return "Hi " + name();
        }
    }

    interface Shouting {
        String name();

        default String shout() {
            return name().toUpperCase() + "!";
        }
    }

    // Behaviours are "mixed in" through default methods
    static class User implements Named, Shouting {
        public String name() {
            return "ravi";
        }
    }

    public static void main(String[] args) {
        User u = new User();
        System.out.println(u.hello());
        System.out.println(u.shout());
    }
}
