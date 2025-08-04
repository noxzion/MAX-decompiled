package defpackage;

import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import java.util.concurrent.CopyOnWriteArraySet;
import one.me.calls.impl.service.CallServiceImpl;
import one.me.common.drawable.SavedMessagesIconDrawable;
import one.me.profile.screens.changeowner.ChangeOwnerScreen;
import org.apache.http.util.LangUtils;
import org.webrtc.PeerConnectionFactory;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes.dex */
public final /* synthetic */ class di1 implements s16 {
    public final /* synthetic */ int a;

    public /* synthetic */ di1(int i) {
        this.a = i;
    }

    @Override // defpackage.s16
    public final Object invoke() {
        int i = 4;
        switch (this.a) {
            case 0:
                return new al1();
            case 1:
                dj1 dj1Var = CallServiceImpl.w0;
                return (cq1) z11.a.getAccessor().c(cq1.class);
            case 2:
                dj1 dj1Var2 = CallServiceImpl.w0;
                return z11.a.c();
            case 3:
                dj1 dj1Var3 = CallServiceImpl.w0;
                return (n11) z11.a.getAccessor().c(n11.class);
            case 4:
                dj1 dj1Var4 = CallServiceImpl.w0;
                return (nnc) z11.a.getAccessor().c(nnc.class);
            case 5:
                dj1 dj1Var5 = CallServiceImpl.w0;
                return (qna) z11.a.getAccessor().c(qna.class);
            case 6:
                dj1 dj1Var6 = CallServiceImpl.w0;
                return (a61) z11.a.getAccessor().c(a61.class);
            case 7:
                float f = dh4.c().getDisplayMetrics().density * 40.0f;
                return new float[]{f, f, f, f, f, f, f, f};
            case 8:
                return new hwa();
            case 9:
                return new f21();
            case 10:
                return new j5c();
            case 11:
                int i2 = hl1.Z0;
                return -231920335;
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                return Boolean.valueOf(((kb5) ((jb5) bh1.a.getAccessor().d(jb5.class).getValue())).r());
            case 13:
                ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
                shapeDrawable.getPaint().setColor(-15263716);
                return shapeDrawable;
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                ShapeDrawable shapeDrawable2 = new ShapeDrawable(new OvalShape());
                shapeDrawable2.getPaint().setColor(-1559425779);
                return shapeDrawable2;
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                ShapeDrawable shapeDrawable3 = new ShapeDrawable(new OvalShape());
                shapeDrawable3.getPaint().setColor(-869546428);
                shapeDrawable3.getPaint().setStyle(Paint.Style.STROKE);
                shapeDrawable3.getPaint().setStrokeWidth(dh4.c().getDisplayMetrics().density * 4.0f);
                shapeDrawable3.getPaint().setAntiAlias(true);
                return new InsetDrawable((Drawable) shapeDrawable3, a24.X(2 * dh4.c().getDisplayMetrics().density));
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                return new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{-1559425779, 0, 0});
            case LangUtils.HASH_SEED /* 17 */:
                float f2 = dh4.c().getDisplayMetrics().density * 20.0f;
                return new float[]{f2, f2, f2, f2, f2, f2, f2, f2};
            case 18:
                return (qka) z11.a.getAccessor().c(qka.class);
            case 19:
                return new yn1();
            case 20:
                return icd.a(1, 1, 2);
            case 21:
                return new CopyOnWriteArraySet();
            case 22:
                return new CopyOnWriteArraySet();
            case 23:
                return p23.B(":call-active", ":call-answer", ":call-user", ":call-chat", ":call-join-link");
            case SavedMessagesIconDrawable.NORMAL_ICON_SIZE /* 24 */:
                return Integer.valueOf(unb.ic_call_16);
            case 25:
                return Integer.valueOf(unb.ic_video_16);
            case 26:
                return new jz1();
            case 27:
                k77[] k77VarArr = ChangeOwnerScreen.y0;
                return mnc.CHAT_INFO_CHANGE_OWNER;
            case 28:
                k77[] k77VarArr2 = ChangeOwnerScreen.y0;
                return new lj8(new hd1(i), (h9) null, 6);
            default:
                return new kc3(f2a.R, new hge(h2a.n), 2, false);
        }
    }
}
