/*
 * SPDX-FileCopyrightText: Copyright (c) 2026 Archer (KnightOfTheBow)
 * SPDX-License-Identifier: MIT
 */

package archer.openglerrorsuppressor.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.renderpearl.backend.opengl.GlDebug;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

@Mixin(value = GlDebug.class, remap = false)
public class GlDebugMixin {
    @Unique
    private static final Set<String> openglerrorsuppressor$LOGGED_GL_ERRORS = ConcurrentHashMap.newKeySet();

    @Inject(method = "printDebugLog(IIIIIJJ)V", at = @At(value = "INVOKE", target = "Lorg/slf4j/Logger;info(Ljava/lang/String;Ljava/lang/Object;)V"), cancellable = true)
    private void printDebugLog(int source, int type, int id, int severity, int length, long message, long userParam, CallbackInfo info, @Local(ordinal = 0) String msg) {
        if (openglerrorsuppressor$LOGGED_GL_ERRORS.contains(msg) || !openglerrorsuppressor$LOGGED_GL_ERRORS.add(msg)) {
            info.cancel();
        }
    }
}