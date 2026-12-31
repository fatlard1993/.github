package testtimes.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.fabricmc.fabric.api.client.gametest.v1.FabricClientGameTest;
import net.fabricmc.fabric.api.client.gametest.v1.context.ClientGameTestContext;
import net.fabricmc.fabric.impl.client.gametest.FabricClientGameTestRunner;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

/** One line a test, printed even when it throws. The name comes last: suite.py reads the line. */
@Mixin(value = FabricClientGameTestRunner.class, remap = false)
abstract class RunnerMixin {
	@WrapOperation(method = "*", at = @At(value = "INVOKE", target = "Lnet/fabricmc/fabric/api/client/gametest/v1/FabricClientGameTest;runTest(Lnet/fabricmc/fabric/api/client/gametest/v1/context/ClientGameTestContext;)V"))
	private static void testtimes$timed(FabricClientGameTest test, ClientGameTestContext context, Operation<Void> run) {
		long began = System.nanoTime();
		boolean passed = false;
		try {
			run.call(test, context);
			passed = true;
		} finally {
			System.out.println("[testtimes] " + (System.nanoTime() - began) / 1_000_000 + " ms " + (passed ? "ok " : "threw ") + test.getClass().getName());
		}
	}
}
