package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.InsetDrawable;
import android.os.Looper;
import android.os.strictmode.CustomViolation;
import android.os.strictmode.DiskReadViolation;
import android.os.strictmode.UntaggedSocketViolation;
import android.text.BoringLayout;
import android.view.VelocityTracker;
import java.lang.annotation.Annotation;
import java.nio.channels.AsynchronousSocketChannel;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import one.me.chatscreen.videomsg.VideoMessageWidget;
import one.me.common.drawable.SavedMessagesIconDrawable;
import one.me.devmenu.threadsviewer.ThreadsStateViewerScreen;
import one.me.startconversation.StartConversationScreen;
import one.me.stickerssettings.StickersSettingsScreen;
import org.apache.http.util.LangUtils;
import org.webrtc.PeerConnectionFactory;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes2.dex */
public final /* synthetic */ class opd implements s16 {
    public final /* synthetic */ int a;

    public /* synthetic */ opd(int i) {
        this.a = i;
    }

    @Override // defpackage.s16
    public final Object invoke() {
        jue jueVar = jue.a;
        boolean zQ = false;
        switch (this.a) {
            case 0:
                k77[] k77VarArr = StartConversationScreen.L0;
                ipd ipdVar = ipd.a;
                return new dqd(ipdVar.getAccessor().d(pae.class), ipdVar.getAccessor().d(Context.class), ipdVar.getAccessor().d(gsc.class), (ok3) ipdVar.getAccessor().c(ok3.class), ipdVar.getAccessor().d(vs7.class), ipdVar.getAccessor().d(bv2.class), ipdVar.getAccessor().d(ap3.class), ipdVar.b());
            case 1:
                k77[] k77VarArr2 = StartConversationScreen.L0;
                return new xf0(zf0.a.getAccessor().d(kp3.class), true, null, 46);
            case 2:
                return eja.e;
            case 3:
                return new bhd(false);
            case 4:
                return new bhd(true);
            case 5:
                k77[] k77VarArr3 = StickersSettingsScreen.Y;
                return mnc.SETTINGS_STICKERS;
            case 6:
                k77[] k77VarArr4 = StickersSettingsScreen.Y;
                uwd uwdVar = uwd.a;
                Context context = (Context) uwdVar.getAccessor().c(Context.class);
                pae paeVar = (pae) uwdVar.getAccessor().c(pae.class);
                r7e r7eVarD = uwdVar.getAccessor().d(zsd.class);
                uwdVar.getAccessor().d(v2c.class);
                return new gxd(context, paeVar, r7eVarD, uwdVar.getAccessor().d(fa5.class), uwdVar.getAccessor().d(l95.class));
            case 7:
                return new gk9();
            case 8:
                ht7 ht7Var = new ht7();
                u1c u1cVar = new u1c(12);
                ijd ijdVar = new ijd();
                u1cVar.invoke(ijdVar);
                ht7Var.put(DiskReadViolation.class, new uzd(ijdVar.a));
                u1c u1cVar2 = new u1c(13);
                ijd ijdVar2 = new ijd();
                u1cVar2.invoke(ijdVar2);
                ht7Var.put(UntaggedSocketViolation.class, new uzd(ijdVar2.a));
                ArrayList arrayList = new ArrayList();
                arrayList.add(Collections.singletonList("com.google.android.gms"));
                ht7Var.put(CustomViolation.class, new uzd(arrayList));
                return ht7Var.b();
            case 9:
                c2e[] c2eVarArrValues = c2e.values();
                String[] strArr = {"updated", "removed", "cleared", "opened", "authorized"};
                Annotation[][] annotationArr = {null, null, null, null, null};
                nz4 nz4Var = new nz4(c2eVarArrValues.length);
                int length = c2eVarArrValues.length;
                int i = 0;
                int i2 = 0;
                while (i < length) {
                    c2e c2eVar = c2eVarArrValues[i];
                    int i3 = i2 + 1;
                    String strName = (String) cs.Z(i2, strArr);
                    if (strName == null) {
                        strName = c2eVar.name();
                    }
                    nz4Var.k(strName, false);
                    Annotation[] annotationArr2 = (Annotation[]) cs.Z(i2, annotationArr);
                    if (annotationArr2 != null) {
                        for (Annotation annotation : annotationArr2) {
                            int i4 = nz4Var.d;
                            List[] listArr = nz4Var.f;
                            List arrayList2 = listArr[i4];
                            if (arrayList2 == null) {
                                arrayList2 = new ArrayList(1);
                                listArr[nz4Var.d] = arrayList2;
                            }
                            arrayList2.add(annotation);
                        }
                    }
                    i++;
                    i2 = i3;
                }
                return new qz4(c2eVarArrValues, nz4Var);
            case 10:
                return VelocityTracker.obtain();
            case 11:
                int i5 = b7e.w0;
                return jueVar;
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setShape(0);
                gradientDrawable.setCornerRadius(dh4.c().getDisplayMetrics().density * 20.0f);
                gradientDrawable.setSize(a24.X(51 * dh4.c().getDisplayMetrics().density), a24.X(31 * dh4.c().getDisplayMetrics().density));
                return gradientDrawable;
            case 13:
                GradientDrawable gradientDrawable2 = new GradientDrawable();
                gradientDrawable2.setShape(0);
                gradientDrawable2.setCornerRadius(dh4.c().getDisplayMetrics().density * 20.0f);
                gradientDrawable2.setSize(a24.X(51 * dh4.c().getDisplayMetrics().density), a24.X(31 * dh4.c().getDisplayMetrics().density));
                return gradientDrawable2;
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                GradientDrawable gradientDrawable3 = new GradientDrawable();
                gradientDrawable3.setShape(0);
                gradientDrawable3.setCornerRadius(dh4.c().getDisplayMetrics().density * 20.0f);
                gradientDrawable3.setSize(a24.X(51 * dh4.c().getDisplayMetrics().density), a24.X(31 * dh4.c().getDisplayMetrics().density));
                return gradientDrawable3;
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                GradientDrawable gradientDrawable4 = new GradientDrawable();
                gradientDrawable4.setShape(0);
                gradientDrawable4.setCornerRadius(dh4.c().getDisplayMetrics().density * 20.0f);
                gradientDrawable4.setSize(a24.X(51 * dh4.c().getDisplayMetrics().density), a24.X(31 * dh4.c().getDisplayMetrics().density));
                return gradientDrawable4;
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                GradientDrawable gradientDrawable5 = new GradientDrawable();
                gradientDrawable5.setShape(1);
                float f = 20;
                gradientDrawable5.setSize(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(f * dh4.c().getDisplayMetrics().density));
                return gradientDrawable5;
            case LangUtils.HASH_SEED /* 17 */:
                GradientDrawable gradientDrawable6 = new GradientDrawable();
                gradientDrawable6.setShape(1);
                float f2 = 24;
                gradientDrawable6.setSize(a24.X(dh4.c().getDisplayMetrics().density * f2), a24.X(f2 * dh4.c().getDisplayMetrics().density));
                return gradientDrawable6;
            case 18:
                return new hb5();
            case 19:
                wce[] wceVarArr = {x04.e0, db4.e0, ck9.e0, pb6.e0, wf8.e0};
                HashSet hashSet = new HashSet(ju7.S(5));
                cs.e0(wceVarArr, hashSet);
                return hashSet;
            case 20:
                return Looper.getMainLooper();
            case 21:
                k77[] k77VarArr5 = ThreadsStateViewerScreen.X;
                return new mie((x4a) nie.a.getAccessor().c(x4a.class));
            case 22:
                return AsynchronousSocketChannel.open();
            case 23:
                Paint paint = new Paint();
                paint.setAntiAlias(true);
                paint.setFilterBitmap(true);
                return paint;
            case SavedMessagesIconDrawable.NORMAL_ICON_SIZE /* 24 */:
                Paint paint2 = new Paint();
                paint2.setAntiAlias(true);
                paint2.setFilterBitmap(true);
                return paint2;
            case 25:
                try {
                    Class<?> cls = Class.forName("android.os.SystemProperties");
                    zQ = r1g.q((String) cls.getMethod("get", String.class).invoke(cls, "ro.miui.ui.version.code"));
                } catch (Throwable unused) {
                }
                return Boolean.valueOf(zQ);
            case 26:
                Paint paint3 = new Paint();
                paint3.setAntiAlias(true);
                paint3.setDither(true);
                return paint3;
            case 27:
                BoringLayout.Metrics metrics = new BoringLayout.Metrics();
                c2f.I0.getFontMetricsInt(metrics);
                return metrics;
            case 28:
                k77[] k77VarArr6 = a6f.O0;
                return jueVar;
            default:
                k77[] k77VarArr7 = VideoMessageWidget.y0;
                int iX = a24.X(8 * dh4.c().getDisplayMetrics().density);
                GradientDrawable gradientDrawable7 = new GradientDrawable();
                gradientDrawable7.setShape(1);
                gradientDrawable7.setSize(iX, iX);
                return new InsetDrawable((Drawable) gradientDrawable7, iX);
        }
    }
}
