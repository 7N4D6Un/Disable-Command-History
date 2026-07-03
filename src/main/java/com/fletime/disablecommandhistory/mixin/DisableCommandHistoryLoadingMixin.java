package com.fletime.disablecommandhistory.mixin;

import net.minecraft.client.CommandHistory;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;

@Mixin(CommandHistory.class)
public class DisableCommandHistoryLoadingMixin {

	@Redirect(
		method = "<init>",
		at = @At(
			value = "INVOKE",
			target = "Ljava/nio/file/Files;exists(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z"
		)
	)
	private static boolean disableFileLoading(Path path, LinkOption[] options) {
		return false;
	}
}
