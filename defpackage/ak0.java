package defpackage;

import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.hardware.camera2.TotalCaptureResult;
import android.net.Uri;
import android.os.Bundle;
import android.view.Surface;
import androidx.media3.common.ParserException;
import androidx.media3.exoplayer.image.ImageDecoderException;
import java.io.IOException;
import java.util.Collections;
import org.apache.http.util.LangUtils;
import ru.ok.android.externcalls.sdk.analytics.ApplicationNameProvider;
import ru.ok.android.externcalls.sdk.api.BatchInternalIdResponse;
import ru.ok.android.externcalls.sdk.api.CallInfo;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes2.dex */
public final /* synthetic */ class ak0 implements h67, of3, e26, ApplicationNameProvider, j26, a3b, x89, w1b, kt0, lk0 {
    public final /* synthetic */ int a;

    public /* synthetic */ ak0(int i) {
        this.a = i;
    }

    public static Bitmap b(int i, byte[] bArr) throws ImageDecoderException {
        try {
            return e07.q(bArr, i, null);
        } catch (ParserException e) {
            throw new ImageDecoderException("Could not decode image data with BitmapFactory. (data.length = " + bArr.length + ", input length = " + i + ")", e);
        } catch (IOException e2) {
            throw new ImageDecoderException(e2);
        }
    }

    public boolean a(TotalCaptureResult totalCaptureResult) {
        switch (this.a) {
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                return w30.f(totalCaptureResult, false);
            case 13:
                return w30.f(totalCaptureResult, false);
            default:
                return w30.f(totalCaptureResult, true);
        }
    }

    @Override // defpackage.lk0
    public void accept(Object obj, Object obj2) {
    }

    @Override // defpackage.e26, defpackage.j26
    /* renamed from: apply */
    public Object mo45apply(Object obj) {
        switch (this.a) {
            case 5:
                return ((e75) obj).m().getClass().getSimpleName();
            case 9:
                oa1 oa1Var = (oa1) obj;
                return new lp1(new oa1(oa1Var.c, oa1Var.a, oa1Var.b));
            case 11:
                return dhd.g(Collections.emptyList());
            default:
                t33 t33Var = (t33) obj;
                t33Var.getClass();
                Bundle bundle = new Bundle();
                v1d v1dVar = t33Var.a;
                if (v1dVar != null) {
                    bundle.putBundle(t33.i, v1dVar.b());
                }
                int i = t33Var.b;
                if (i != -1) {
                    bundle.putInt(t33.j, i);
                }
                int i2 = t33Var.c;
                if (i2 != 0) {
                    bundle.putInt(t33.p, i2);
                }
                int i3 = t33Var.d;
                if (i3 != 0) {
                    bundle.putInt(t33.k, i3);
                }
                CharSequence charSequence = t33Var.f;
                if (charSequence != "") {
                    bundle.putCharSequence(t33.l, charSequence);
                }
                Bundle bundle2 = t33Var.g;
                if (!bundle2.isEmpty()) {
                    bundle.putBundle(t33.m, bundle2);
                }
                Uri uri = t33Var.e;
                if (uri != null) {
                    bundle.putParcelable(t33.o, uri);
                }
                boolean z = t33Var.h;
                if (!z) {
                    bundle.putBoolean(t33.n, z);
                }
                return bundle;
        }
    }

    @Override // defpackage.a3b
    public void d(y4e y4eVar) {
        SurfaceTexture surfaceTexture = new SurfaceTexture(0);
        surfaceTexture.setDefaultBufferSize(y4eVar.b.getWidth(), y4eVar.b.getHeight());
        surfaceTexture.detachFromGLContext();
        Surface surface = new Surface(surfaceTexture);
        y4eVar.b(surface, pa2.j(), new cv1(surface, 0, surfaceTexture));
    }

    @Override // defpackage.kt0
    public lt0 e(Bundle bundle) {
        return new y23(bundle.getInt(Integer.toString(0, 36), -1), bundle.getInt(Integer.toString(1, 36), -1), bundle.getInt(Integer.toString(2, 36), -1), bundle.getByteArray(Integer.toString(3, 36)));
    }

    /* JADX WARN: Removed duplicated region for block: B:157:0x016e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // defpackage.x89
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object f(defpackage.ws8 r20) {
        /*
            Method dump skipped, instructions count: 573
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ak0.f(ws8):java.lang.Object");
    }

    @Override // ru.ok.android.externcalls.sdk.analytics.ApplicationNameProvider
    public String getName() {
        return "";
    }

    @Override // defpackage.h67
    public Object parse(m67 m67Var) {
        switch (this.a) {
            case 0:
                return BatchInternalIdResponse.parse(m67Var);
            default:
                return CallInfo.parse(m67Var);
        }
    }

    @Override // defpackage.w1b
    public boolean test(Object obj) {
        tf3 tf3VarK;
        i22 i22Var = (i22) obj;
        switch (this.a) {
            case LangUtils.HASH_SEED /* 17 */:
                return (i22Var.J() && (tf3VarK = i22Var.k()) != null && tf3VarK.s()) ? false : true;
            default:
                return i22Var.J();
        }
    }

    @Override // defpackage.of3
    public void accept(Object obj) {
        switch (this.a) {
            case 2:
                udd.s("zo0", "Failed to delete all botCommands", (Throwable) obj);
                break;
            case 3:
                udd.s("zo0", "Failed to store botCommands", (Throwable) obj);
                break;
            case 6:
                udd.s("uv0", "onViewCreated: failed", (Throwable) obj);
                break;
            case 10:
                udd.s("lb1", "loadInternal: failed", (Throwable) obj);
                break;
            case 18:
                ((y52) obj).L = 0L;
                break;
            case 19:
                udd.s("t52", "updateChatLastSearchClickTimeAsync: failed", (Throwable) obj);
                break;
            case 20:
                udd.s("t52", "error while localRemoveChat", (Throwable) obj);
                break;
            case 21:
                udd.s("t52", "updateChatWriteTimeAsync: failed", (Throwable) obj);
                break;
            case 22:
                ((y52) obj).m0 = null;
                break;
            case 26:
                ((gi3) obj).j = 2;
                break;
            case 27:
                udd.s("ContactController", "changeLastSearchClickTimeAsync: failed", (Throwable) obj);
                break;
            default:
                udd.s("ContactController", "changeLastShowingUnknownContactBar: failed", (Throwable) obj);
                break;
        }
    }
}
