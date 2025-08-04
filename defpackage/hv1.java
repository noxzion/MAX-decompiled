package defpackage;

import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.SparseArray;
import androidx.camera.camera2.Camera2Config$DefaultProvider;
import androidx.camera.core.impl.MetadataHolderService;
import java.lang.reflect.InvocationTargetException;
import java.util.Objects;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class hv1 {
    public static final Object l = new Object();
    public static final SparseArray m = new SparseArray();
    public final otf a = new otf(9);
    public final Object b = new Object();
    public final iv1 c;
    public final Executor d;
    public final Handler e;
    public zd2 f;
    public mn g;
    public ls1 h;
    public final ucc i;
    public final vn1 j;
    public int k;

    public hv1(Context context) {
        Object objH;
        Bundle bundle;
        Object objH2;
        Object objH3;
        vn1 vn1VarF;
        String string;
        boolean z = true;
        this.k = 1;
        Context contextG = fja.g(context);
        while (true) {
            if (!(contextG instanceof ContextWrapper)) {
                break;
            }
            if (contextG instanceof Application) {
                break;
            }
            contextG = ((ContextWrapper) contextG).getBaseContext();
        }
        try {
            Context contextG2 = fja.g(context);
            Bundle bundle2 = contextG2.getPackageManager().getServiceInfo(new ComponentName(contextG2, (Class<?>) MetadataHolderService.class), 640).metaData;
            string = bundle2 != null ? bundle2.getString("androidx.camera.core.impl.MetadataHolderService.DEFAULT_CONFIG_PROVIDER") : null;
        } catch (PackageManager.NameNotFoundException | ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | NullPointerException | InvocationTargetException unused) {
        }
        Camera2Config$DefaultProvider camera2Config$DefaultProvider = string == null ? null : (Camera2Config$DefaultProvider) Class.forName(string).getDeclaredConstructor(null).newInstance(null);
        if (camera2Config$DefaultProvider == null) {
            throw new IllegalStateException("CameraX is not configured properly. The most likely cause is you did not include a default implementation in your build such as 'camera-camera2'.");
        }
        iv1 cameraXConfig = camera2Config$DefaultProvider.getCameraXConfig();
        this.c = cameraXConfig;
        z80 z80Var = iv1.z0;
        hga hgaVar = cameraXConfig.a;
        hgaVar.getClass();
        try {
            objH = hgaVar.h(z80Var);
        } catch (IllegalArgumentException unused2) {
            objH = null;
        }
        alb albVarA = (alb) objH;
        if (albVarA != null) {
            albVarA.toString();
        } else {
            try {
                bundle = context.getPackageManager().getServiceInfo(new ComponentName(context, (Class<?>) dlb.class), 640).metaData;
            } catch (PackageManager.NameNotFoundException unused3) {
            }
            albVarA = bundle == null ? null : elb.a(context, bundle);
            Objects.toString(albVarA);
        }
        if (albVarA == null) {
            albVarA = clb.b;
            Objects.toString(albVarA);
        }
        clb.c.a.v(albVarA);
        iv1 iv1Var = this.c;
        z80 z80Var2 = iv1.X;
        hga hgaVar2 = iv1Var.a;
        hgaVar2.getClass();
        try {
            objH2 = hgaVar2.h(z80Var2);
        } catch (IllegalArgumentException unused4) {
            objH2 = null;
        }
        Executor executor = (Executor) objH2;
        iv1 iv1Var2 = this.c;
        z80 z80Var3 = iv1.Y;
        hga hgaVar3 = iv1Var2.a;
        hgaVar3.getClass();
        try {
            objH3 = hgaVar3.h(z80Var3);
        } catch (IllegalArgumentException unused5) {
            objH3 = null;
        }
        Handler handler = (Handler) objH3;
        this.d = executor == null ? new yt1() : executor;
        if (handler == null) {
            HandlerThread handlerThread = new HandlerThread("CameraX-scheduler", 10);
            handlerThread.start();
            this.e = Handler.createAsync(handlerThread.getLooper());
        } else {
            this.e = handler;
        }
        Integer num = (Integer) this.c.d(iv1.Z, null);
        synchronized (l) {
            try {
                if (num != null) {
                    e07.l(num.intValue(), "minLogLevel", 3, 6);
                    SparseArray sparseArray = m;
                    sparseArray.put(num.intValue(), Integer.valueOf(sparseArray.get(num.intValue()) != null ? ((Integer) sparseArray.get(num.intValue())).intValue() + 1 : 1));
                    if (sparseArray.size() == 0 || sparseArray.get(3) != null) {
                        hwf.c = 3;
                    } else if (sparseArray.get(4) != null) {
                        hwf.c = 4;
                    } else if (sparseArray.get(5) != null) {
                        hwf.c = 5;
                    } else if (sparseArray.get(6) != null) {
                        hwf.c = 6;
                    }
                }
            } finally {
            }
        }
        iv1 iv1Var3 = this.c;
        iv1Var3.getClass();
        z80 z80Var4 = iv1.y0;
        Object objH4 = ucc.a;
        hga hgaVar4 = iv1Var3.a;
        hgaVar4.getClass();
        try {
            objH4 = hgaVar4.h(z80Var4);
        } catch (IllegalArgumentException unused6) {
        }
        ucc uccVar = (ucc) objH4;
        Objects.requireNonNull(uccVar);
        long jA = uccVar.a();
        this.i = uccVar instanceof vu1 ? ((vu1) uccVar).c(jA) : new ake(jA, uccVar);
        synchronized (this.b) {
            if (this.k != 1) {
                z = false;
            }
            e07.p("CameraX.initInternal() should only be called once per instance", z);
            this.k = 2;
            vn1VarF = hwf.f(new j9(this, 14, context));
        }
        this.j = vn1VarF;
    }
}
