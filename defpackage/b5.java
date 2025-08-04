package defpackage;

import android.accounts.AccountManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.drawable.InsetDrawable;
import android.media.AudioManager;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Space;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import one.me.common.drawable.SavedMessagesIconDrawable;
import org.apache.http.util.LangUtils;
import org.webrtc.MediaStreamTrack;
import org.webrtc.PeerConnectionFactory;
import ru.ok.android.externcalls.analytics.internal.upload.MultiFileUploader;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes2.dex */
public final /* synthetic */ class b5 implements s16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Context b;

    public /* synthetic */ b5(Context context, int i) {
        this.a = i;
        this.b = context;
    }

    @Override // defpackage.s16
    public final Object invoke() {
        switch (this.a) {
            case 0:
                return AccountManager.get(this.b);
            case 1:
                return gq3.b(this.b, phc.p0);
            case 2:
                return new InsetDrawable(gq3.b(this.b, phc.L0), a24.X(8 * dh4.c().getDisplayMetrics().density));
            case 3:
                return new InsetDrawable(gq3.b(this.b, phc.H0), a24.X(8 * dh4.c().getDisplayMetrics().density));
            case 4:
                return (AudioManager) this.b.getSystemService(MediaStreamTrack.AUDIO_TRACK_KIND);
            case 5:
                return new gce(this.b);
            case 6:
                w39 w39Var = new w39(this.b);
                float f = 28;
                w39Var.setBounds(0, 0, a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(f * dh4.c().getDisplayMetrics().density));
                return w39Var;
            case 7:
                return udd.C(this.b);
            case 8:
                return udd.C(this.b);
            case 9:
                sm1 sm1Var = new sm1(this.b, null);
                sm1Var.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
                sm1Var.setMode(qm1.c);
                sm1Var.setVideoLayoutUpdatesControllerProvider(new a01(23));
                return sm1Var;
            case 10:
                return udd.C(this.b);
            case 11:
                Space space = new Space(this.b);
                space.setId(View.generateViewId());
                space.setLayoutParams(new re3(-1, 0));
                return space;
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                Space space2 = new Space(this.b);
                space2.setId(View.generateViewId());
                space2.setLayoutParams(new re3(-1, 0));
                return space2;
            case 13:
                dgc dgcVar = new dgc(this.b, null);
                dgcVar.setId(o1a.y1);
                dgcVar.setMode(yfc.b);
                float f2 = 60;
                dgcVar.setImageSize(new zfc(a24.X(dh4.c().getDisplayMetrics().density * f2), a24.X(f2 * dh4.c().getDisplayMetrics().density)));
                dgcVar.setLayoutParams(new re3(-2, -2));
                dgcVar.setButtonPadding(a24.X(5 * dh4.c().getDisplayMetrics().density));
                dgcVar.setVisibility(8);
                return dgcVar;
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                dgc dgcVar2 = new dgc(this.b, null);
                dgcVar2.setId(o1a.x1);
                dgcVar2.setMode(yfc.a);
                float f3 = 60;
                dgcVar2.setImageSize(new zfc(a24.X(dh4.c().getDisplayMetrics().density * f3), a24.X(f3 * dh4.c().getDisplayMetrics().density)));
                dgcVar2.setLayoutParams(new re3(-2, -2));
                dgcVar2.setButtonPadding(a24.X(5 * dh4.c().getDisplayMetrics().density));
                dgcVar2.setVisibility(8);
                return dgcVar2;
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                return udd.C(this.b);
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                hxb hxbVar = new hxb(this.b);
                float f4 = 60;
                hxbVar.setBounds(0, 0, a24.X(dh4.c().getDisplayMetrics().density * f4), a24.X(f4 * dh4.c().getDisplayMetrics().density));
                return hxbVar;
            case LangUtils.HASH_SEED /* 17 */:
                TextView textView = new TextView(this.b);
                textView.setId(o1a.u1);
                textView.setGravity(17);
                nte.w.b(textView, yq4.b);
                textView.setMaxLines(2);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                textView.setTextColor(-855638017);
                textView.setVisibility(8);
                textView.setLayoutParams(new re3(-1, -2));
                return textView;
            case 18:
                jdd jddVar = new jdd(this.b);
                idd iddVar = jddVar.b;
                iddVar.c(false);
                jddVar.onThemeChanged(qda.a);
                jddVar.o = a24.X(30 * dh4.c().getDisplayMetrics().density);
                gdd gddVar = gdd.b;
                hdd hddVar = iddVar.y0;
                k77[] k77VarArr = idd.E0;
                hddVar.o1(iddVar, k77VarArr[2], gddVar);
                iddVar.getClass();
                iddVar.z0.o1(iddVar, k77VarArr[3], Long.valueOf(MultiFileUploader.UPLOAD_NEXT_INTERVAL));
                return jddVar;
            case 19:
                TextView textView2 = new TextView(this.b);
                textView2.setId(o1a.v1);
                textView2.setGravity(17);
                textView2.setMaxLines(2);
                textView2.setEllipsize(TextUtils.TruncateAt.END);
                nte.m.b(textView2, yq4.b);
                textView2.setTextColor(-1107296257);
                textView2.setVisibility(8);
                textView2.setLayoutParams(new re3(-1, -2));
                return textView2;
            case 20:
                zj1 zj1Var = new zj1(this.b, null);
                zj1Var.setId(o1a.A1);
                zj1Var.setLayoutParams(new re3(-1, -2));
                zj1Var.setVisibility(8);
                return zj1Var;
            case 21:
                return gq3.b(this.b, n1a.c0);
            case 22:
                return gq3.b(this.b, n1a.j0);
            case 23:
                return gq3.b(this.b, n1a.Z);
            case SavedMessagesIconDrawable.NORMAL_ICON_SIZE /* 24 */:
                f11 f11Var = new f11(this.b);
                f11Var.setLayoutParams(new re3(-1, -1));
                f11Var.setVisibility(8);
                return f11Var;
            case 25:
                jdd jddVar2 = new jdd(this.b);
                idd iddVar2 = jddVar2.b;
                iddVar2.c(false);
                jddVar2.onThemeChanged(qda.a);
                gdd gddVar2 = gdd.b;
                hdd hddVar2 = iddVar2.y0;
                k77[] k77VarArr2 = idd.E0;
                hddVar2.o1(iddVar2, k77VarArr2[2], gddVar2);
                iddVar2.getClass();
                iddVar2.z0.o1(iddVar2, k77VarArr2[3], Long.valueOf(MultiFileUploader.UPLOAD_NEXT_INTERVAL));
                jddVar2.o = -a24.X(70 * dh4.c().getDisplayMetrics().density);
                return jddVar2;
            case 26:
                AppCompatImageView appCompatImageView = new AppCompatImageView(this.b, null);
                float f5 = 32;
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(a24.X(dh4.c().getDisplayMetrics().density * f5), a24.X(f5 * dh4.c().getDisplayMetrics().density));
                layoutParams.gravity = 8388629;
                appCompatImageView.setLayoutParams(layoutParams);
                appCompatImageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                urd.B(new ex1(3, null, 0), appCompatImageView);
                int iX = a24.X(6 * dh4.c().getDisplayMetrics().density);
                appCompatImageView.setPadding(iX, iX, iX, iX);
                return appCompatImageView;
            case 27:
                Context context = this.b;
                return new zd5(context, new yd5(context));
            case 28:
                TextView textView3 = new TextView(this.b);
                nte.o.b(textView3, yq4.b);
                textView3.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
                float f6 = 12;
                textView3.setPaddingRelative(a24.X(dh4.c().getDisplayMetrics().density * f6), a24.X(4 * dh4.c().getDisplayMetrics().density), a24.X(f6 * dh4.c().getDisplayMetrics().density), textView3.getPaddingBottom());
                textView3.setTextColor(km4.y0.r(textView3).getText().b);
                return textView3;
            default:
                SharedPreferences sharedPreferences = this.b.getSharedPreferences("one.me.sdk.design.theme", 0);
                sharedPreferences.getAll();
                return sharedPreferences;
        }
    }

    public /* synthetic */ b5(Context context, cf1 cf1Var) {
        this.a = 9;
        this.b = context;
    }
}
