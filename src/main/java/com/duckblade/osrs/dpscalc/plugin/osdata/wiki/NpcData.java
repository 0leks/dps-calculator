package com.duckblade.osrs.dpscalc.plugin.osdata.wiki;

import lombok.Builder;
import lombok.Value;
import lombok.extern.jackson.Jacksonized;

/**
 * Aggregate data type for a single NPC's multiple calc properties.
 */
@Value
@Jacksonized
@Builder
public class NpcData
{
	public int id;
	public String name;
	public String version;
	public String image;
	public int level;
	public int speed;
	public String[] style;
	public int size;
	public String max_hit;
	public Skills skills;
	public Offensive offensive;
	public Defensive defensive;
	// attributes
	// immunities
	public boolean is_slayer_monster;
	public Weakness weakness;
}
