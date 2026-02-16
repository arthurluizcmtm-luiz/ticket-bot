import net.dv8tion.jda.api.*;
import net.dv8tion.jda.api.entities.channel.concrete.TextChannel;
import net.dv8tion.jda.api.events.channel.ChannelCreateEvent;
import net.dv8tion.jda.api.hooks.ListenerAdapter;
import net.dv8tion.jda.api.requests.GatewayIntent;

import javax.security.auth.login.LoginException;

import static spark.Spark.*;

public class Main extends ListenerAdapter {

    private static final String TOKEN = System.getenv("MTQ3MjgzNTA1ODM2MzY2MjQ5MA.Gt2SYc.IXMuwGgrXjbdB1enqHhcV-oMzAuS9jGpxpJ9aQ");
    private static final String CATEGORY_ID = "1472787240307392532";

    public static void main(String[] args) throws LoginException {

        JDABuilder.createDefault(TOKEN)
                .enableIntents(GatewayIntent.GUILDS, GatewayIntent.GUILD_MESSAGES)
                .addEventListeners(new Main())
                .build();

        System.out.println("Bot iniciado!");

        startDashboard();
    }

    public static void startDashboard() {
        port(4567);

        get("/", (req, res) -> """
            <html>
            <body style='background:#111;color:white;text-align:center;margin-top:100px;font-family:sans-serif;'>
            <h2>Login Dashboard</h2>
            <form method='post' action='/login'>
            <input type='password' name='password' placeholder='Senha'/>
            <button type='submit'>Entrar</button>
            </form>
            </body>
            </html>
        """);

        post("/login", (req, res) -> {
            String pass = req.queryParams("password");
            if ("4971a".equals(pass)) {
                return """
                    <html>
                    <body style='background:#111;color:white;text-align:center;margin-top:100px;font-family:sans-serif;'>
                    <h1>Bot Online ✅</h1>
                    </body>
                    </html>
                """;
            } else {
                return "Senha incorreta!";
            }
        });
    }

    @Override
    public void onChannelCreate(ChannelCreateEvent event) {

        if (event.getChannel() instanceof TextChannel channel) {

            if (channel.getParentCategory() != null &&
                channel.getParentCategory().getId().equals(CATEGORY_ID)) {

                channel.sendMessage("Aoba").queue();
            }
        }
    }
}
