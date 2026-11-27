package com.gtaguniversal.inspired;
import java.util.*;
public final class ModCatalog {
 public static List<ModDefinition> all(){
  return Arrays.asList(
   new ModDefinition("comfort_recenter","Quick Recenter","Recenter the companion panel; does not alter game movement.","UTILITY",false),
   new ModDefinition("movement_profile","Movement Profile","Requires a supported game adapter and game permission.","MOVEMENT",true),
   new ModDefinition("air_control","Air Control","Requires a supported game adapter and game permission.","MOVEMENT",true),
   new ModDefinition("visual_marker","Visual Markers","Requires a supported game adapter.","VISUALS",true),
   new ModDefinition("spawn_asset","Asset Spawner","Requires a supported game spawn API; asset discovery alone cannot spawn objects.","SPAWNER",true)
  );
 }
}
