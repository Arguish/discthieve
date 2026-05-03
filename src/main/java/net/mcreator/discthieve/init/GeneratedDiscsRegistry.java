package net.mcreator.discthieve.init;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.item.Item;

import net.mcreator.discthieve.DiscthieveMod;

import java.util.ArrayList;
import java.util.List;

public final class GeneratedDiscsRegistry {
	private GeneratedDiscsRegistry() {
	}

	public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(DiscthieveMod.MODID);
	public static final DeferredRegister<SoundEvent> SOUNDS = DeferredRegister.create(Registries.SOUND_EVENT, DiscthieveMod.MODID);
	private static final List<DeferredItem<Item>> GENERATED_DISC_ITEMS = new ArrayList<>();

	static {
		GENERATED_DISC_ITEMS.add(ITEMS.register("beau_young_prince_let_go", () -> new Item(new Item.Properties().jukeboxPlayable(ResourceKey.create(Registries.JUKEBOX_SONG, ResourceLocation.fromNamespaceAndPath(DiscthieveMod.MODID, "beau_young_prince_let_go"))))));
		GENERATED_DISC_ITEMS.add(ITEMS.register("blood_sweat_tears_from_the_series_arcane_league_of_legends", () -> new Item(new Item.Properties().jukeboxPlayable(ResourceKey.create(Registries.JUKEBOX_SONG, ResourceLocation.fromNamespaceAndPath(DiscthieveMod.MODID, "blood_sweat_tears_from_the_series_arcane_league_of_legends"))))));
		GENERATED_DISC_ITEMS.add(ITEMS.register("cocktail_molotov_from_the_series_arcane_league_of_legends", () -> new Item(new Item.Properties().jukeboxPlayable(ResourceKey.create(Registries.JUKEBOX_SONG, ResourceLocation.fromNamespaceAndPath(DiscthieveMod.MODID, "cocktail_molotov_from_the_series_arcane_league_of_legends"))))));
		GENERATED_DISC_ITEMS.add(ITEMS.register("come_play_from_the_series_arcane_league_of_legends", () -> new Item(new Item.Properties().jukeboxPlayable(ResourceKey.create(Registries.JUKEBOX_SONG, ResourceLocation.fromNamespaceAndPath(DiscthieveMod.MODID, "come_play_from_the_series_arcane_league_of_legends"))))));
		GENERATED_DISC_ITEMS.add(ITEMS.register("dirty_little_animals_from_the_series_arcane_league_of_legends", () -> new Item(new Item.Properties().jukeboxPlayable(ResourceKey.create(Registries.JUKEBOX_SONG, ResourceLocation.fromNamespaceAndPath(DiscthieveMod.MODID, "dirty_little_animals_from_the_series_arcane_league_of_legends"))))));
		GENERATED_DISC_ITEMS.add(ITEMS.register("dynasties_and_dystopia_from_the_series_arcane_league_of_legends", () -> new Item(new Item.Properties().jukeboxPlayable(ResourceKey.create(Registries.JUKEBOX_SONG, ResourceLocation.fromNamespaceAndPath(DiscthieveMod.MODID, "dynasties_and_dystopia_from_the_series_arcane_league_of_legends"))))));
		GENERATED_DISC_ITEMS.add(ITEMS.register("elevate", () -> new Item(new Item.Properties().jukeboxPlayable(ResourceKey.create(Registries.JUKEBOX_SONG, ResourceLocation.fromNamespaceAndPath(DiscthieveMod.MODID, "elevate"))))));
		GENERATED_DISC_ITEMS.add(ITEMS.register("enemy_from_the_series_arcane_league_of_legends", () -> new Item(new Item.Properties().jukeboxPlayable(ResourceKey.create(Registries.JUKEBOX_SONG, ResourceLocation.fromNamespaceAndPath(DiscthieveMod.MODID, "enemy_from_the_series_arcane_league_of_legends"))))));
		GENERATED_DISC_ITEMS.add(ITEMS.register("familia", () -> new Item(new Item.Properties().jukeboxPlayable(ResourceKey.create(Registries.JUKEBOX_SONG, ResourceLocation.fromNamespaceAndPath(DiscthieveMod.MODID, "familia"))))));
		GENERATED_DISC_ITEMS.add(ITEMS.register("fantastic_demo_version_from_the_series_arcane_league_of_legends", () -> new Item(new Item.Properties().jukeboxPlayable(ResourceKey.create(Registries.JUKEBOX_SONG, ResourceLocation.fromNamespaceAndPath(DiscthieveMod.MODID, "fantastic_demo_version_from_the_series_arcane_league_of_legends"))))));
		GENERATED_DISC_ITEMS.add(ITEMS.register("fantastic_from_the_series_arcane_league_of_legends", () -> new Item(new Item.Properties().jukeboxPlayable(ResourceKey.create(Registries.JUKEBOX_SONG, ResourceLocation.fromNamespaceAndPath(DiscthieveMod.MODID, "fantastic_from_the_series_arcane_league_of_legends"))))));
		GENERATED_DISC_ITEMS.add(ITEMS.register("fantastic_live_from_vevo_from_the_series_arcane_league_of_legends", () -> new Item(new Item.Properties().jukeboxPlayable(ResourceKey.create(Registries.JUKEBOX_SONG, ResourceLocation.fromNamespaceAndPath(DiscthieveMod.MODID, "fantastic_live_from_vevo_from_the_series_arcane_league_of_legends"))))));
		GENERATED_DISC_ITEMS.add(ITEMS.register("goodbye_from_the_series_arcane_league_of_legends", () -> new Item(new Item.Properties().jukeboxPlayable(ResourceKey.create(Registries.JUKEBOX_SONG, ResourceLocation.fromNamespaceAndPath(DiscthieveMod.MODID, "goodbye_from_the_series_arcane_league_of_legends"))))));
		GENERATED_DISC_ITEMS.add(ITEMS.register("guns_for_hire_from_the_series_arcane_league_of_legends", () -> new Item(new Item.Properties().jukeboxPlayable(ResourceKey.create(Registries.JUKEBOX_SONG, ResourceLocation.fromNamespaceAndPath(DiscthieveMod.MODID, "guns_for_hire_from_the_series_arcane_league_of_legends"))))));
		GENERATED_DISC_ITEMS.add(ITEMS.register("heavy_is_the_crown_original_score_from_the_series_arcane_league_of_legends", () -> new Item(new Item.Properties().jukeboxPlayable(ResourceKey.create(Registries.JUKEBOX_SONG, ResourceLocation.fromNamespaceAndPath(DiscthieveMod.MODID, "heavy_is_the_crown_original_score_from_the_series_arcane_league_of_legends"))))));
		GENERATED_DISC_ITEMS.add(ITEMS.register("hellfire_from_the_series_arcane_league_of_legends", () -> new Item(new Item.Properties().jukeboxPlayable(ResourceKey.create(Registries.JUKEBOX_SONG, ResourceLocation.fromNamespaceAndPath(DiscthieveMod.MODID, "hellfire_from_the_series_arcane_league_of_legends"))))));
		GENERATED_DISC_ITEMS.add(ITEMS.register("i_can_t_hear_it_now_from_the_series_arcane_league_of_legends", () -> new Item(new Item.Properties().jukeboxPlayable(ResourceKey.create(Registries.JUKEBOX_SONG, ResourceLocation.fromNamespaceAndPath(DiscthieveMod.MODID, "i_can_t_hear_it_now_from_the_series_arcane_league_of_legends"))))));
		GENERATED_DISC_ITEMS.add(ITEMS.register("i_can_t_hear_it_now_live_from_vevo_from_the_series_arcane_league_of_legends", () -> new Item(new Item.Properties().jukeboxPlayable(ResourceKey.create(Registries.JUKEBOX_SONG, ResourceLocation.fromNamespaceAndPath(DiscthieveMod.MODID, "i_can_t_hear_it_now_live_from_vevo_from_the_series_arcane_league_of_legends"))))));
		GENERATED_DISC_ITEMS.add(ITEMS.register("invincible", () -> new Item(new Item.Properties().jukeboxPlayable(ResourceKey.create(Registries.JUKEBOX_SONG, ResourceLocation.fromNamespaceAndPath(DiscthieveMod.MODID, "invincible"))))));
		GENERATED_DISC_ITEMS.add(ITEMS.register("isha_s_song_from_the_series_arcane_league_of_legends", () -> new Item(new Item.Properties().jukeboxPlayable(ResourceKey.create(Registries.JUKEBOX_SONG, ResourceLocation.fromNamespaceAndPath(DiscthieveMod.MODID, "isha_s_song_from_the_series_arcane_league_of_legends"))))));
		GENERATED_DISC_ITEMS.add(ITEMS.register("juice_wrld_seezyn_hide", () -> new Item(new Item.Properties().jukeboxPlayable(ResourceKey.create(Registries.JUKEBOX_SONG, ResourceLocation.fromNamespaceAndPath(DiscthieveMod.MODID, "juice_wrld_seezyn_hide"))))));
		GENERATED_DISC_ITEMS.add(ITEMS.register("ma_meilleure_ennemie_from_the_series_arcane_league_of_legends", () -> new Item(new Item.Properties().jukeboxPlayable(ResourceKey.create(Registries.JUKEBOX_SONG, ResourceLocation.fromNamespaceAndPath(DiscthieveMod.MODID, "ma_meilleure_ennemie_from_the_series_arcane_league_of_legends"))))));
		GENERATED_DISC_ITEMS.add(ITEMS.register("ma_meilleure_ennemie_ft_coldplay_from_the_series_arcane_league_of_legends", () -> new Item(new Item.Properties().jukeboxPlayable(ResourceKey.create(Registries.JUKEBOX_SONG, ResourceLocation.fromNamespaceAndPath(DiscthieveMod.MODID, "ma_meilleure_ennemie_ft_coldplay_from_the_series_arcane_league_of_legends"))))));
		GENERATED_DISC_ITEMS.add(ITEMS.register("misfit_toys_from_the_series_arcane_league_of_legends", () -> new Item(new Item.Properties().jukeboxPlayable(ResourceKey.create(Registries.JUKEBOX_SONG, ResourceLocation.fromNamespaceAndPath(DiscthieveMod.MODID, "misfit_toys_from_the_series_arcane_league_of_legends"))))));
		GENERATED_DISC_ITEMS.add(ITEMS.register("our_love_from_the_series_arcane_league_of_legends", () -> new Item(new Item.Properties().jukeboxPlayable(ResourceKey.create(Registries.JUKEBOX_SONG, ResourceLocation.fromNamespaceAndPath(DiscthieveMod.MODID, "our_love_from_the_series_arcane_league_of_legends"))))));
		GENERATED_DISC_ITEMS.add(ITEMS.register("paint_the_town_blue_bloodpop_remix_from_the_series_arcane_league_of_legends", () -> new Item(new Item.Properties().jukeboxPlayable(ResourceKey.create(Registries.JUKEBOX_SONG, ResourceLocation.fromNamespaceAndPath(DiscthieveMod.MODID, "paint_the_town_blue_bloodpop_remix_from_the_series_arcane_league_of_legends"))))));
		GENERATED_DISC_ITEMS.add(ITEMS.register("paint_the_town_blue_from_the_series_arcane_league_of_legends", () -> new Item(new Item.Properties().jukeboxPlayable(ResourceKey.create(Registries.JUKEBOX_SONG, ResourceLocation.fromNamespaceAndPath(DiscthieveMod.MODID, "paint_the_town_blue_from_the_series_arcane_league_of_legends"))))));
		GENERATED_DISC_ITEMS.add(ITEMS.register("playground_from_the_series_arcane_league_of_legends", () -> new Item(new Item.Properties().jukeboxPlayable(ResourceKey.create(Registries.JUKEBOX_SONG, ResourceLocation.fromNamespaceAndPath(DiscthieveMod.MODID, "playground_from_the_series_arcane_league_of_legends"))))));
		GENERATED_DISC_ITEMS.add(ITEMS.register("rebel_heart_from_the_series_arcane_league_of_legends", () -> new Item(new Item.Properties().jukeboxPlayable(ResourceKey.create(Registries.JUKEBOX_SONG, ResourceLocation.fromNamespaceAndPath(DiscthieveMod.MODID, "rebel_heart_from_the_series_arcane_league_of_legends"))))));
		GENERATED_DISC_ITEMS.add(ITEMS.register("remember_me_from_the_series_arcane_league_of_legends", () -> new Item(new Item.Properties().jukeboxPlayable(ResourceKey.create(Registries.JUKEBOX_SONG, ResourceLocation.fromNamespaceAndPath(DiscthieveMod.MODID, "remember_me_from_the_series_arcane_league_of_legends"))))));
		GENERATED_DISC_ITEMS.add(ITEMS.register("renegade_we_never_run_from_the_series_arcane_league_of_legends", () -> new Item(new Item.Properties().jukeboxPlayable(ResourceKey.create(Registries.JUKEBOX_SONG, ResourceLocation.fromNamespaceAndPath(DiscthieveMod.MODID, "renegade_we_never_run_from_the_series_arcane_league_of_legends"))))));
		GENERATED_DISC_ITEMS.add(ITEMS.register("scared_of_the_dark", () -> new Item(new Item.Properties().jukeboxPlayable(ResourceKey.create(Registries.JUKEBOX_SONG, ResourceLocation.fromNamespaceAndPath(DiscthieveMod.MODID, "scared_of_the_dark"))))));
		GENERATED_DISC_ITEMS.add(ITEMS.register("snakes_from_the_series_arcane_league_of_legends", () -> new Item(new Item.Properties().jukeboxPlayable(ResourceKey.create(Registries.JUKEBOX_SONG, ResourceLocation.fromNamespaceAndPath(DiscthieveMod.MODID, "snakes_from_the_series_arcane_league_of_legends"))))));
		GENERATED_DISC_ITEMS.add(ITEMS.register("spin_the_wheel_from_the_series_arcane_league_of_legends", () -> new Item(new Item.Properties().jukeboxPlayable(ResourceKey.create(Registries.JUKEBOX_SONG, ResourceLocation.fromNamespaceAndPath(DiscthieveMod.MODID, "spin_the_wheel_from_the_series_arcane_league_of_legends"))))));
		GENERATED_DISC_ITEMS.add(ITEMS.register("start_a_riot", () -> new Item(new Item.Properties().jukeboxPlayable(ResourceKey.create(Registries.JUKEBOX_SONG, ResourceLocation.fromNamespaceAndPath(DiscthieveMod.MODID, "start_a_riot"))))));
		GENERATED_DISC_ITEMS.add(ITEMS.register("sucker_from_the_series_arcane_league_of_legends", () -> new Item(new Item.Properties().jukeboxPlayable(ResourceKey.create(Registries.JUKEBOX_SONG, ResourceLocation.fromNamespaceAndPath(DiscthieveMod.MODID, "sucker_from_the_series_arcane_league_of_legends"))))));
		GENERATED_DISC_ITEMS.add(ITEMS.register("sunflower", () -> new Item(new Item.Properties().jukeboxPlayable(ResourceKey.create(Registries.JUKEBOX_SONG, ResourceLocation.fromNamespaceAndPath(DiscthieveMod.MODID, "sunflower"))))));
		GENERATED_DISC_ITEMS.add(ITEMS.register("the_beast_from_the_series_arcane_league_of_legends", () -> new Item(new Item.Properties().jukeboxPlayable(ResourceKey.create(Registries.JUKEBOX_SONG, ResourceLocation.fromNamespaceAndPath(DiscthieveMod.MODID, "the_beast_from_the_series_arcane_league_of_legends"))))));
		GENERATED_DISC_ITEMS.add(ITEMS.register("the_line_from_the_series_arcane_league_of_legends", () -> new Item(new Item.Properties().jukeboxPlayable(ResourceKey.create(Registries.JUKEBOX_SONG, ResourceLocation.fromNamespaceAndPath(DiscthieveMod.MODID, "the_line_from_the_series_arcane_league_of_legends"))))));
		GENERATED_DISC_ITEMS.add(ITEMS.register("to_ashes_and_blood_from_the_series_arcane_league_of_legends", () -> new Item(new Item.Properties().jukeboxPlayable(ResourceKey.create(Registries.JUKEBOX_SONG, ResourceLocation.fromNamespaceAndPath(DiscthieveMod.MODID, "to_ashes_and_blood_from_the_series_arcane_league_of_legends"))))));
		GENERATED_DISC_ITEMS.add(ITEMS.register("wasteland_from_the_series_arcane_league_of_legends", () -> new Item(new Item.Properties().jukeboxPlayable(ResourceKey.create(Registries.JUKEBOX_SONG, ResourceLocation.fromNamespaceAndPath(DiscthieveMod.MODID, "wasteland_from_the_series_arcane_league_of_legends"))))));
		GENERATED_DISC_ITEMS.add(ITEMS.register("wasteland_live_from_vevo_from_the_series_arcane_league_of_legends", () -> new Item(new Item.Properties().jukeboxPlayable(ResourceKey.create(Registries.JUKEBOX_SONG, ResourceLocation.fromNamespaceAndPath(DiscthieveMod.MODID, "wasteland_live_from_vevo_from_the_series_arcane_league_of_legends"))))));
		GENERATED_DISC_ITEMS.add(ITEMS.register("way_up", () -> new Item(new Item.Properties().jukeboxPlayable(ResourceKey.create(Registries.JUKEBOX_SONG, ResourceLocation.fromNamespaceAndPath(DiscthieveMod.MODID, "way_up"))))));
		GENERATED_DISC_ITEMS.add(ITEMS.register("what_have_they_done_to_us_from_the_series_arcane_league_of_legends", () -> new Item(new Item.Properties().jukeboxPlayable(ResourceKey.create(Registries.JUKEBOX_SONG, ResourceLocation.fromNamespaceAndPath(DiscthieveMod.MODID, "what_have_they_done_to_us_from_the_series_arcane_league_of_legends"))))));
		GENERATED_DISC_ITEMS.add(ITEMS.register("what_have_they_done_to_us_ft_sasha_alex_sloan_from_the_series_arcane_league_of_legends", () -> new Item(new Item.Properties().jukeboxPlayable(ResourceKey.create(Registries.JUKEBOX_SONG, ResourceLocation.fromNamespaceAndPath(DiscthieveMod.MODID, "what_have_they_done_to_us_ft_sasha_alex_sloan_from_the_series_arcane_league_of_legends"))))));
		GENERATED_DISC_ITEMS.add(ITEMS.register("what_s_up_danger", () -> new Item(new Item.Properties().jukeboxPlayable(ResourceKey.create(Registries.JUKEBOX_SONG, ResourceLocation.fromNamespaceAndPath(DiscthieveMod.MODID, "what_s_up_danger"))))));
		GENERATED_DISC_ITEMS.add(ITEMS.register("when_everything_went_wrong_from_the_series_arcane_league_of_legends", () -> new Item(new Item.Properties().jukeboxPlayable(ResourceKey.create(Registries.JUKEBOX_SONG, ResourceLocation.fromNamespaceAndPath(DiscthieveMod.MODID, "when_everything_went_wrong_from_the_series_arcane_league_of_legends"))))));
		GENERATED_DISC_ITEMS.add(ITEMS.register("worlds_collide_inspired_by_arcane_league_of_legends", () -> new Item(new Item.Properties().jukeboxPlayable(ResourceKey.create(Registries.JUKEBOX_SONG, ResourceLocation.fromNamespaceAndPath(DiscthieveMod.MODID, "worlds_collide_inspired_by_arcane_league_of_legends"))))));
		SOUNDS.register("beau_young_prince_let_go", () -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath(DiscthieveMod.MODID, "beau_young_prince_let_go")));
		SOUNDS.register("blood_sweat_tears_from_the_series_arcane_league_of_legends", () -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath(DiscthieveMod.MODID, "blood_sweat_tears_from_the_series_arcane_league_of_legends")));
		SOUNDS.register("cocktail_molotov_from_the_series_arcane_league_of_legends", () -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath(DiscthieveMod.MODID, "cocktail_molotov_from_the_series_arcane_league_of_legends")));
		SOUNDS.register("come_play_from_the_series_arcane_league_of_legends", () -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath(DiscthieveMod.MODID, "come_play_from_the_series_arcane_league_of_legends")));
		SOUNDS.register("dirty_little_animals_from_the_series_arcane_league_of_legends", () -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath(DiscthieveMod.MODID, "dirty_little_animals_from_the_series_arcane_league_of_legends")));
		SOUNDS.register("dynasties_and_dystopia_from_the_series_arcane_league_of_legends", () -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath(DiscthieveMod.MODID, "dynasties_and_dystopia_from_the_series_arcane_league_of_legends")));
		SOUNDS.register("elevate", () -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath(DiscthieveMod.MODID, "elevate")));
		SOUNDS.register("enemy_from_the_series_arcane_league_of_legends", () -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath(DiscthieveMod.MODID, "enemy_from_the_series_arcane_league_of_legends")));
		SOUNDS.register("familia", () -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath(DiscthieveMod.MODID, "familia")));
		SOUNDS.register("fantastic_demo_version_from_the_series_arcane_league_of_legends", () -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath(DiscthieveMod.MODID, "fantastic_demo_version_from_the_series_arcane_league_of_legends")));
		SOUNDS.register("fantastic_from_the_series_arcane_league_of_legends", () -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath(DiscthieveMod.MODID, "fantastic_from_the_series_arcane_league_of_legends")));
		SOUNDS.register("fantastic_live_from_vevo_from_the_series_arcane_league_of_legends", () -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath(DiscthieveMod.MODID, "fantastic_live_from_vevo_from_the_series_arcane_league_of_legends")));
		SOUNDS.register("goodbye_from_the_series_arcane_league_of_legends", () -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath(DiscthieveMod.MODID, "goodbye_from_the_series_arcane_league_of_legends")));
		SOUNDS.register("guns_for_hire_from_the_series_arcane_league_of_legends", () -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath(DiscthieveMod.MODID, "guns_for_hire_from_the_series_arcane_league_of_legends")));
		SOUNDS.register("heavy_is_the_crown_original_score_from_the_series_arcane_league_of_legends", () -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath(DiscthieveMod.MODID, "heavy_is_the_crown_original_score_from_the_series_arcane_league_of_legends")));
		SOUNDS.register("hellfire_from_the_series_arcane_league_of_legends", () -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath(DiscthieveMod.MODID, "hellfire_from_the_series_arcane_league_of_legends")));
		SOUNDS.register("i_can_t_hear_it_now_from_the_series_arcane_league_of_legends", () -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath(DiscthieveMod.MODID, "i_can_t_hear_it_now_from_the_series_arcane_league_of_legends")));
		SOUNDS.register("i_can_t_hear_it_now_live_from_vevo_from_the_series_arcane_league_of_legends", () -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath(DiscthieveMod.MODID, "i_can_t_hear_it_now_live_from_vevo_from_the_series_arcane_league_of_legends")));
		SOUNDS.register("invincible", () -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath(DiscthieveMod.MODID, "invincible")));
		SOUNDS.register("isha_s_song_from_the_series_arcane_league_of_legends", () -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath(DiscthieveMod.MODID, "isha_s_song_from_the_series_arcane_league_of_legends")));
		SOUNDS.register("juice_wrld_seezyn_hide", () -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath(DiscthieveMod.MODID, "juice_wrld_seezyn_hide")));
		SOUNDS.register("ma_meilleure_ennemie_from_the_series_arcane_league_of_legends", () -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath(DiscthieveMod.MODID, "ma_meilleure_ennemie_from_the_series_arcane_league_of_legends")));
		SOUNDS.register("ma_meilleure_ennemie_ft_coldplay_from_the_series_arcane_league_of_legends", () -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath(DiscthieveMod.MODID, "ma_meilleure_ennemie_ft_coldplay_from_the_series_arcane_league_of_legends")));
		SOUNDS.register("misfit_toys_from_the_series_arcane_league_of_legends", () -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath(DiscthieveMod.MODID, "misfit_toys_from_the_series_arcane_league_of_legends")));
		SOUNDS.register("our_love_from_the_series_arcane_league_of_legends", () -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath(DiscthieveMod.MODID, "our_love_from_the_series_arcane_league_of_legends")));
		SOUNDS.register("paint_the_town_blue_bloodpop_remix_from_the_series_arcane_league_of_legends", () -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath(DiscthieveMod.MODID, "paint_the_town_blue_bloodpop_remix_from_the_series_arcane_league_of_legends")));
		SOUNDS.register("paint_the_town_blue_from_the_series_arcane_league_of_legends", () -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath(DiscthieveMod.MODID, "paint_the_town_blue_from_the_series_arcane_league_of_legends")));
		SOUNDS.register("playground_from_the_series_arcane_league_of_legends", () -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath(DiscthieveMod.MODID, "playground_from_the_series_arcane_league_of_legends")));
		SOUNDS.register("rebel_heart_from_the_series_arcane_league_of_legends", () -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath(DiscthieveMod.MODID, "rebel_heart_from_the_series_arcane_league_of_legends")));
		SOUNDS.register("remember_me_from_the_series_arcane_league_of_legends", () -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath(DiscthieveMod.MODID, "remember_me_from_the_series_arcane_league_of_legends")));
		SOUNDS.register("renegade_we_never_run_from_the_series_arcane_league_of_legends", () -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath(DiscthieveMod.MODID, "renegade_we_never_run_from_the_series_arcane_league_of_legends")));
		SOUNDS.register("scared_of_the_dark", () -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath(DiscthieveMod.MODID, "scared_of_the_dark")));
		SOUNDS.register("snakes_from_the_series_arcane_league_of_legends", () -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath(DiscthieveMod.MODID, "snakes_from_the_series_arcane_league_of_legends")));
		SOUNDS.register("spin_the_wheel_from_the_series_arcane_league_of_legends", () -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath(DiscthieveMod.MODID, "spin_the_wheel_from_the_series_arcane_league_of_legends")));
		SOUNDS.register("start_a_riot", () -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath(DiscthieveMod.MODID, "start_a_riot")));
		SOUNDS.register("sucker_from_the_series_arcane_league_of_legends", () -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath(DiscthieveMod.MODID, "sucker_from_the_series_arcane_league_of_legends")));
		SOUNDS.register("sunflower", () -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath(DiscthieveMod.MODID, "sunflower")));
		SOUNDS.register("the_beast_from_the_series_arcane_league_of_legends", () -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath(DiscthieveMod.MODID, "the_beast_from_the_series_arcane_league_of_legends")));
		SOUNDS.register("the_line_from_the_series_arcane_league_of_legends", () -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath(DiscthieveMod.MODID, "the_line_from_the_series_arcane_league_of_legends")));
		SOUNDS.register("to_ashes_and_blood_from_the_series_arcane_league_of_legends", () -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath(DiscthieveMod.MODID, "to_ashes_and_blood_from_the_series_arcane_league_of_legends")));
		SOUNDS.register("wasteland_from_the_series_arcane_league_of_legends", () -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath(DiscthieveMod.MODID, "wasteland_from_the_series_arcane_league_of_legends")));
		SOUNDS.register("wasteland_live_from_vevo_from_the_series_arcane_league_of_legends", () -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath(DiscthieveMod.MODID, "wasteland_live_from_vevo_from_the_series_arcane_league_of_legends")));
		SOUNDS.register("way_up", () -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath(DiscthieveMod.MODID, "way_up")));
		SOUNDS.register("what_have_they_done_to_us_from_the_series_arcane_league_of_legends", () -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath(DiscthieveMod.MODID, "what_have_they_done_to_us_from_the_series_arcane_league_of_legends")));
		SOUNDS.register("what_have_they_done_to_us_ft_sasha_alex_sloan_from_the_series_arcane_league_of_legends", () -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath(DiscthieveMod.MODID, "what_have_they_done_to_us_ft_sasha_alex_sloan_from_the_series_arcane_league_of_legends")));
		SOUNDS.register("what_s_up_danger", () -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath(DiscthieveMod.MODID, "what_s_up_danger")));
		SOUNDS.register("when_everything_went_wrong_from_the_series_arcane_league_of_legends", () -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath(DiscthieveMod.MODID, "when_everything_went_wrong_from_the_series_arcane_league_of_legends")));
		SOUNDS.register("worlds_collide_inspired_by_arcane_league_of_legends", () -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath(DiscthieveMod.MODID, "worlds_collide_inspired_by_arcane_league_of_legends")));
	}

	public static void register(IEventBus modEventBus) {
		ITEMS.register(modEventBus);
		SOUNDS.register(modEventBus);
		modEventBus.addListener(GeneratedDiscsRegistry::addToCreativeTab);
	}

	private static void addToCreativeTab(BuildCreativeModeTabContentsEvent event) {
		if (event.getTabKey() == DiscthieveModTabs.DISC_THIEVE.getKey()) {
			for (DeferredItem<Item> deferredItem : GENERATED_DISC_ITEMS) {
				event.accept(deferredItem.get());
			}
		}
	}
}
