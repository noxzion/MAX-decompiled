package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.graphics.BitmapFactory;
import android.media.AudioRecord;
import android.net.Uri;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;
import org.apache.http.HttpStatus;
import org.webrtc.EglBase;
import org.webrtc.EglThread;
import org.webrtc.audio.WebRtcAudioRecord;

/* loaded from: classes.dex */
public final /* synthetic */ class rz3 implements Callable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ rz3(Object obj, int i, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        ServiceInfo serviceInfo;
        String str;
        int i = -1;
        int i2 = 0;
        String str2 = null;
        switch (this.a) {
            case 0:
                sz3 sz3Var = (sz3) this.b;
                sz3Var.getClass();
                byte[] bArr = (byte[]) this.c;
                return e07.q(bArr, bArr.length, sz3Var.c);
            case 1:
                Uri uri = (Uri) this.c;
                sz3 sz3Var2 = (sz3) this.b;
                qz3 qz3VarA = sz3Var2.b.a();
                BitmapFactory.Options options = sz3Var2.c;
                try {
                    qz3VarA.G(new yz3(uri, 0L, -1L));
                    byte[] bArrCopyOf = new byte[LockFreeTaskQueueCore.MIN_ADD_SPIN_CAPACITY];
                    int i3 = 0;
                    while (i2 != -1) {
                        if (i3 == bArrCopyOf.length) {
                            bArrCopyOf = Arrays.copyOf(bArrCopyOf, bArrCopyOf.length * 2);
                        }
                        i2 = qz3VarA.read(bArrCopyOf, i3, bArrCopyOf.length - i3);
                        if (i2 != -1) {
                            i3 += i2;
                        }
                    }
                    byte[] bArrCopyOf2 = Arrays.copyOf(bArrCopyOf, i3);
                    return e07.q(bArrCopyOf2, bArrCopyOf2.length, options);
                } finally {
                    qz3VarA.close();
                }
            case 2:
                return EglThread.lambda$create$0((EglBase.Context) this.b, (int[]) this.c);
            case 3:
                return Long.valueOf(((gy9) ((w95) this.b).a).f(5, (long[]) this.c));
            case 4:
                Context context = (Context) this.b;
                Intent intent = (Intent) this.c;
                b0d b0dVarT = b0d.t();
                ((ArrayDeque) b0dVarT.X).offer(intent);
                Intent intent2 = new Intent("com.google.firebase.MESSAGING_EVENT");
                intent2.setPackage(context.getPackageName());
                synchronized (b0dVarT) {
                    try {
                        String str3 = (String) b0dVarT.b;
                        if (str3 != null) {
                            str2 = str3;
                        } else {
                            ResolveInfo resolveInfoResolveService = context.getPackageManager().resolveService(intent2, 0);
                            if (resolveInfoResolveService != null && (serviceInfo = resolveInfoResolveService.serviceInfo) != null && context.getPackageName().equals(serviceInfo.packageName) && (str = serviceInfo.name) != null) {
                                if (str.startsWith(".")) {
                                    b0dVarT.b = context.getPackageName() + serviceInfo.name;
                                } else {
                                    b0dVarT.b = serviceInfo.name;
                                }
                                str2 = (String) b0dVarT.b;
                            }
                        }
                    } finally {
                    }
                }
                if (str2 != null) {
                    intent2.setClassName(context.getPackageName(), str2);
                }
                try {
                    if ((b0dVarT.w(context) ? kef.c(context, intent2) : context.startService(intent2)) == null) {
                        i = HttpStatus.SC_NOT_FOUND;
                    }
                } catch (IllegalStateException e) {
                    e.toString();
                    i = HttpStatus.SC_PAYMENT_REQUIRED;
                } catch (SecurityException unused) {
                    i = HttpStatus.SC_UNAUTHORIZED;
                }
                return Integer.valueOf(i);
            case 5:
                vs7 vs7Var = (vs7) this.b;
                vs7Var.getClass();
                long jNanoTime = System.nanoTime();
                List<prc> listA = ((csc) vs7Var.s.get()).a((String) this.c);
                zb9 zb9Var = new zb9((Object) null);
                zb9 zb9Var2 = new zb9((Object) null);
                zb9 zb9Var3 = new zb9((Object) null);
                ArrayList arrayList = new ArrayList(listA.size());
                for (prc prcVar : listA) {
                    i22 i22Var = prcVar.o;
                    if (i22Var == null || zb9Var.d(i22Var.a)) {
                        tf3 tf3Var = prcVar.X;
                        if (tf3Var == null || zb9Var2.d(tf3Var.n())) {
                            ym8 ym8Var = prcVar.Y;
                            if (ym8Var != null) {
                                long j = ym8Var.a;
                                if (!zb9Var3.d(j)) {
                                    zb9Var3.a(j);
                                    arrayList.add(prcVar);
                                }
                            }
                            arrayList.add(prcVar);
                        } else {
                            zb9Var2.a(tf3Var.n());
                            arrayList.add(prcVar);
                        }
                    } else {
                        zb9Var.a(prcVar.o.a);
                        arrayList.add(prcVar);
                    }
                }
                udd.I("vs7", "localSearchWorker, local search finish: %d ms", Long.valueOf(TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - jNanoTime)));
                return arrayList;
            case 6:
                return ((jic) this.b).a.a((yk) this.c);
            case 7:
                return Long.valueOf(((jee) this.b).b((List) this.c));
            case 8:
                return (xfe) ((yfe) this.b).a.get((CharSequence) this.c);
            case 9:
                j3f j3fVar = (j3f) this.b;
                j3fVar.getClass();
                a3f a3fVar = (a3f) this.c;
                udd.p("j3f", "newConversion: for data = %s", a3fVar);
                e06 e06Var = new e06();
                e06Var.o = j3fVar.c.a("mp4").getAbsolutePath();
                e06Var.b = a3fVar;
                return new z2f(e06Var);
            default:
                return ((WebRtcAudioRecord) this.b).lambda$scheduleLogRecordingConfigurationsTask$0((AudioRecord) this.c);
        }
    }
}
