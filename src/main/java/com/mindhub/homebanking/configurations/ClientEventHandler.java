@Component
@RepositoryEventHandler(Client.class)
public class ClientEventHandler {

    @Autowired
    private PasswordEncoder passwordEncoder;

    @HandleBeforeCreate
    public void handleClientCreate(Client client) {
        if (client.getPassword() != null && !client.getPassword().startsWith("$2a$")) {
            client.setPassword(passwordEncoder.encode(client.getPassword()));
        }
        if (client.getRole() == null) {
            client.setRole("CLIENT");
        }
    }
}
