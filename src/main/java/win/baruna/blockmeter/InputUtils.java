package win.baruna.blockmeter;

import com.mojang.blaze3d.platform.InputConstants;
import com.mojang.blaze3d.platform.Window;
import java.nio.FloatBuffer;
import net.minecraft.client.Minecraft;
import org.lwjgl.sdl.SDLMouse;

public interface InputUtils {
    default Window window() {
        return Minecraft.getInstance().getWindow();
    }

    /**
     * @param key SDL scancode (see {@code InputConstants.KEY_*})
     */
    default boolean isKey(int key) {
        return InputConstants.isKeyDown(key);
    }

    /**
     * @param button SDL mouse button, 1-based (see {@code InputConstants.MOUSE_BUTTON_*})
     */
    default boolean isMouseButtonDown(int button) {
        if (button < 1 || button > 32) return false;
        int state = SDLMouse.SDL_GetMouseState((FloatBuffer) null, (FloatBuffer) null);
        return (state & (1 << (button - 1))) != 0;
    }

    default boolean isShift() {
        return isKey(InputConstants.KEY_LSHIFT) || isKey(InputConstants.KEY_RSHIFT);
    }

    default boolean isCtrl() {
        return isKey(InputConstants.KEY_LCONTROL) || isKey(InputConstants.KEY_RCONTROL);
    }
}
