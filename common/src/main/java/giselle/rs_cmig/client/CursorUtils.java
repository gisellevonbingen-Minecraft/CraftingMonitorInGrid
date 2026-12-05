package giselle.rs_cmig.client;

import org.lwjgl.glfw.GLFW;

import net.minecraft.client.Minecraft;
import net.minecraft.util.Mth;

public class CursorUtils
{
	private static CursorPosition pendingCursor;

	public static void rememberCursor()
	{
		var minecraft = Minecraft.getInstance();
		var mouseHandler = minecraft.mouseHandler;
		pendingCursor = new CursorPosition(mouseHandler.xpos(), mouseHandler.ypos());
	}

	public static void restoreCursor()
	{
		if (pendingCursor == null)
		{
			return;
		}

		var minecraft = Minecraft.getInstance();
		var cursor = pendingCursor;

		pendingCursor = null;
		var window = minecraft.getWindow();
		var x = Mth.clamp(cursor.x(), 0, window.getScreenWidth() - 1);
		var y = Mth.clamp(cursor.y(), 0, window.getScreenHeight() - 1);
		GLFW.glfwSetCursorPos(window.getWindow(), x, y);
	}

	private record CursorPosition(double x, double y)
	{

	}

}
