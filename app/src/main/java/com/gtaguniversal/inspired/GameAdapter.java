package com.gtaguniversal.inspired;
import java.util.List;

/** Per-game bridge. Only implement against a documented, permitted game API. */
public interface GameAdapter {
 String id();
 String name();
 boolean available();
 List<String> capabilities();
 void setMovement(String feature, boolean enabled, Result callback);
 void spawn(String assetId, int count, Result callback);
 interface Result { void complete(boolean ok, String message); }
}
