package de.nurnoah.testnoah.Testnoah.Commands;

import de.nurnoah.testnoah.Testnoah.Main;
import org.bukkit.*;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Item;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerDropItemEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.scheduler.BukkitRunnable;
import java.util.ArrayList;
import java.util.List;

//Bukkit.broadcastMessage(ChatColor.DARK_AQUA.toString() +  "Die Koordinaten von " + ChatColor.UNDERLINE + player.getName()  + ChatColor.RESET + ChatColor.DARK_AQUA + " sind: " + ChatColor.AQUA + x + " " + y + " " + z);
public class LocationCommand implements CommandExecutor{
    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (sender instanceof Player) {
            Player player = (Player) sender;
            // Prüfen Sie, ob ein Spielername als Argument angegeben wurde
            if (args.length > 0) {
                // Holen Sie sich den Spieler, dessen Koordinaten angezeigt werden sollen
                String playerName = args[0];
                Player targetPlayer = Bukkit.getPlayer(playerName);
                if (targetPlayer != null) {
                    // Holen Sie sich die aktuellen Koordinaten des Spielers
                    int x = targetPlayer.getLocation().getBlockX();
                    int y = targetPlayer.getLocation().getBlockY();
                    int z = targetPlayer.getLocation().getBlockZ();

                    //gibt dem spieler glowing
                    targetPlayer.addPotionEffect(new PotionEffect(PotionEffectType.GLOWING, 600,1));

                    //compass
                    //erstellt compass
                    ItemStack compass = new ItemStack(Material.COMPASS);
                    ItemMeta meta = compass.getItemMeta();
                    meta.addEnchant(Enchantment.DURABILITY, 1, true);
                    compass.setItemMeta(meta);
                    player.getInventory().addItem(compass);

                    //stellt die location ein
                    Location tl = new Location(player.getWorld(), x, y, z);
                    player.setCompassTarget(tl);

                    //entfernt commpass
                    new BukkitRunnable() {
                        @Override
                        public void run() {
                            player.getInventory().remove(compass);
                            List<Entity> items = new ArrayList<>(player.getWorld().getEntitiesByClass(Item.class));
                            for (Entity entity : items) {
                                if (entity instanceof Item && ((Item) entity).getItemStack().getType() == Material.COMPASS) {
                                    entity.remove();
                                }
                            }
                        }
                    }.runTaskLater(Main.getInstance(), 30 * 20); // 30 Sekunden in Ticks

                    // Senden Sie die Koordinaten an den Spieler, der den Befehl aufgerufen hat
                    Bukkit.broadcastMessage(ChatColor.DARK_AQUA.toString() +  "Die Koordinaten von " + ChatColor.UNDERLINE +
                            targetPlayer.getName()  + ChatColor.RESET + ChatColor.DARK_AQUA + " sind: " + ChatColor.AQUA + x + " " + y + " " + z);
                    return true;
                } else {
                    sender.sendMessage(ChatColor.RED + "Spieler nicht gefunden");
                    return true;
                }
            } else {
                // Holen Sie sich die aktuellen Koordinaten des Spielers
                int x = player.getLocation().getBlockX();
                int y = player.getLocation().getBlockY();
                int z = player.getLocation().getBlockZ();

                //gibt dem spiler glowing
                player.addPotionEffect(new PotionEffect(PotionEffectType.GLOWING, 600,1));

                // Senden Sie die Koordinaten an den Spieler, der den Befehl aufgerufen hat
                Bukkit.broadcastMessage(ChatColor.DARK_AQUA.toString() +  "Die Koordinaten von " + ChatColor.UNDERLINE +
                        player.getName()  + ChatColor.RESET + ChatColor.DARK_AQUA + " sind: " + ChatColor.AQUA + x + " " + y + " " + z);
                return true;
            }

        }
        return false;
    }

}
