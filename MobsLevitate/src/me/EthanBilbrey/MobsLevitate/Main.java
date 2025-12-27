package me.EthanBilbrey.MobsLevitate;

import java.util.List;

import org.bukkit.Bukkit;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerToggleSneakEvent;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

public class Main extends JavaPlugin implements Listener
{
	@Override
	public void onEnable() 
	{
		getServer().getPluginManager().registerEvents(this, this);
	}
	@EventHandler
	public void onCrouch(PlayerToggleSneakEvent e) 
	{
		for(Player p : Bukkit.getOnlinePlayers()) 
		{
			List<Entity> entities = p.getNearbyEntities(50, 50, 50);
			for(Entity entity : entities) 
			{
				if(entity instanceof LivingEntity && !(entity instanceof Player)) 
				{
					LivingEntity lentity = (LivingEntity) entity;
					PotionEffect pe = new PotionEffect(PotionEffectType.LEVITATION, 120, 0, true, true);
					lentity.addPotionEffect(pe);
				}
			}
		}
	}
}
