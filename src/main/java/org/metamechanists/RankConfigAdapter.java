package org.metamechanists;

import io.github.pylonmc.rebar.config.ConfigSection;
import io.github.pylonmc.rebar.config.adapter.ConfigAdapter;
import org.jspecify.annotations.NonNull;

import java.lang.reflect.Type;


public class RankConfigAdapter implements ConfigAdapter<Rank> {
    @Override
    public @NonNull Type getType() {
        return Rank.class;
    }

    @Override
    public Rank convert(@NonNull Object value) {
        ConfigSection section = CONFIG_SECTION.convert(value);
        String key = section.getOrThrow("key", STRING);

        return new Rank(
                key,
                section.getOrThrow("icon", ITEM_STACK),
                section.getOrThrow("items", LIST.from(ITEM_STACK)),
                section.getOrThrow("requirements", LIST.from(STRING)),
                section.getOrThrow("rewards", LIST.from(STRING))
        );
    }
}
