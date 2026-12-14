package net.atired.nethermore.init;

import com.mojang.serialization.MapCodec;
import net.atired.nethermore.Nethermore;
import net.minecraft.core.particles.*;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Function;
import java.util.function.Supplier;

public class NMParticleInit {
    public static final DeferredRegister<ParticleType<?>> PARTICLE_TYPES =
            DeferredRegister.create(BuiltInRegistries.PARTICLE_TYPE,  Nethermore.MODID);
    public static final Supplier<SimpleParticleType> WHISPER_PARTICLE = PARTICLE_TYPES.register(
            "whisper",
            () -> new SimpleParticleType(false)
    );
    public static final Supplier<SimpleParticleType> OPEN_PARTICLE = PARTICLE_TYPES.register(
            "open",
            () -> new SimpleParticleType(false)
    );
    public static final Supplier<SimpleParticleType> SOUL_PARTICLE = PARTICLE_TYPES.register(
            "soul",
            () -> new SimpleParticleType(false)
    );
    public static final Supplier<SimpleParticleType> RUNE_PARTICLE = PARTICLE_TYPES.register(
            "rune",
            () -> new SimpleParticleType(false)
    );
    public static final Supplier<SimpleParticleType> TEAR_PARTICLE = PARTICLE_TYPES.register(
            "tear",
            () -> new SimpleParticleType(false)
    );
    public static final Supplier<SimpleParticleType> SOUL_BOOM_PARTICLE = PARTICLE_TYPES.register(
            "soul_boom",
            () -> new SimpleParticleType(false)
    );
    public static final Supplier<SimpleParticleType> PAPER_TRAIL_PARTICLE = PARTICLE_TYPES.register(
            "paper_trail",
            () -> new SimpleParticleType(false)
    );
    public static final Supplier<SimpleParticleType> TAR_POP_PARTICLE = PARTICLE_TYPES.register(
            "tar_pop",
            () -> new SimpleParticleType(false)
    );
    public static final Supplier<SimpleParticleType> TAR_SLOP_PARTICLE = PARTICLE_TYPES.register(
            "tar_slop",
            () -> new SimpleParticleType(false)
    );
    public static final Supplier<SimpleParticleType> HEXATED_SPIKE_PARTICLE = PARTICLE_TYPES.register(
            "hexated_spike",
            () -> new SimpleParticleType(false)
    );
    public static final Supplier<SimpleParticleType> HEXATED_POP_CIRCLE_PARTICLE = PARTICLE_TYPES.register(
            "hexated_pop_circle",
            () -> new SimpleParticleType(false)
    );
    public static final Supplier<ParticleType<BlockParticleOption>> IRIDESCENT_POWDER_PARTICLE = PARTICLE_TYPES.register(
            "iridescent_powder",
            () -> new ParticleType<BlockParticleOption>(false) {
                @Override
                public MapCodec<BlockParticleOption> codec() {
                    Function<ParticleType<BlockParticleOption>, MapCodec<BlockParticleOption>> codecGetter = BlockParticleOption::codec;
                    return  codecGetter.apply(this);
                }

                @Override
                public StreamCodec<? super RegistryFriendlyByteBuf, BlockParticleOption> streamCodec() {
                    Function<ParticleType<BlockParticleOption>,  StreamCodec<? super RegistryFriendlyByteBuf, BlockParticleOption>> codecGetter = BlockParticleOption::streamCodec;
                    return  codecGetter.apply(this);
                }
            }
    );
}
