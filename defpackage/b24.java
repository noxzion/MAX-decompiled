package defpackage;

import android.os.SystemClock;
import java.util.LinkedHashMap;

/* loaded from: classes.dex */
public abstract class b24 {
    public static final LinkedHashMap a;

    static {
        jn jnVarA = zs6.a();
        jnVarA.I("AssetLoader", ws6.o("InputFormat", "OutputFormat"));
        Object[] objArr = {"InputFormat", "OutputFormat", "AcceptedInput", "ProducedOutput", "InputEnded", "OutputEnded"};
        e07.n(6, objArr);
        jnVarA.I("AudioDecoder", ws6.h(6, objArr));
        jnVarA.I("AudioGraph", ws6.o("RegisterNewInputStream", "OutputEnded"));
        Object[] objArr2 = {"RegisterNewInputStream", "OutputFormat", "ProducedOutput"};
        e07.n(3, objArr2);
        jnVarA.I("AudioMixer", ws6.h(3, objArr2));
        Object[] objArr3 = {"InputFormat", "OutputFormat", "AcceptedInput", "ProducedOutput", "InputEnded", "OutputEnded"};
        e07.n(6, objArr3);
        jnVarA.I("AudioEncoder", ws6.h(6, objArr3));
        Object[] objArr4 = {"InputFormat", "OutputFormat", "AcceptedInput", "ProducedOutput", "InputEnded", "OutputEnded"};
        e07.n(6, objArr4);
        jnVarA.I("VideoDecoder", ws6.h(6, objArr4));
        Object[] objArr5 = {"RegisterNewInputStream", "SurfaceTextureInput", "QueueFrame", "QueueBitmap", "QueueTexture", "RenderedToOutputSurface", "OutputTextureRendered", "ReceiveEndOfAllInput", "SignalEnded"};
        e07.n(9, objArr5);
        jnVarA.I("VFP", ws6.h(9, objArr5));
        jnVarA.I("ExternalTextureManager", ws6.o("SignalEOS", "SurfaceTextureTransformFix"));
        jnVarA.I("BitmapTextureManager", ws6.n("SignalEOS"));
        jnVarA.I("TexIdTextureManager", ws6.n("SignalEOS"));
        jnVarA.I("Compositor", ws6.n("OutputTextureRendered"));
        Object[] objArr6 = {"InputFormat", "OutputFormat", "AcceptedInput", "ProducedOutput", "InputEnded", "OutputEnded"};
        e07.n(6, objArr6);
        jnVarA.I("VideoEncoder", ws6.h(6, objArr6));
        jnVarA.I("Muxer", ws6.p("InputFormat", "CanWriteSample", "AcceptedInput", "InputEnded", "OutputEnded"));
        jnVarA.k();
        a = new LinkedHashMap();
        SystemClock.elapsedRealtime();
    }

    public static synchronized void a() {
        synchronized (b24.class) {
        }
    }
}
