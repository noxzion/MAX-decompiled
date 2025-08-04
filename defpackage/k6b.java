package defpackage;

import android.graphics.RenderNode;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.view.animation.PathInterpolator;
import java.util.HashMap;
import java.util.Iterator;
import one.me.common.drawable.SavedMessagesIconDrawable;
import one.me.profile.ProfileScreen;
import one.me.profile.screens.invite.ProfileInviteScreen;
import one.me.profileedit.screens.adminpermissions.ProfileEditAdminPermissionsWidget;
import one.me.sdk.messagewrite.recordcontrols.RecordControlsWidget;
import org.apache.http.util.LangUtils;
import org.json.JSONObject;
import org.webrtc.PeerConnectionFactory;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes2.dex */
public final /* synthetic */ class k6b implements s16 {
    public final /* synthetic */ int a;

    public /* synthetic */ k6b(int i) {
        this.a = i;
    }

    @Override // defpackage.s16
    public final Object invoke() {
        String strOptString;
        String strOptString2;
        switch (this.a) {
            case 0:
                return new c1a(j8a.O0, Integer.valueOf(l8a.x), (Integer) null, Integer.valueOf(phc.N0), (Integer) null, 52);
            case 1:
                return new c1a(j8a.P0, Integer.valueOf(l8a.y), Integer.valueOf(j9a.J), Integer.valueOf(phc.o1), Integer.valueOf(j9a.F), 32);
            case 2:
                return new c1a(j8a.H0, Integer.valueOf(l8a.q), Integer.valueOf(j9a.J), Integer.valueOf(phc.e0), Integer.valueOf(j9a.F), 32);
            case 3:
                return new c1a(j8a.K0, Integer.valueOf(l8a.t), Integer.valueOf(j9a.J), Integer.valueOf(phc.x), Integer.valueOf(j9a.F), 32);
            case 4:
                return new c1a(j8a.J0, Integer.valueOf(l8a.s), Integer.valueOf(j9a.J), Integer.valueOf(phc.x), Integer.valueOf(j9a.F), 32);
            case 5:
                return new c1a(j8a.L0, Integer.valueOf(l8a.u), Integer.valueOf(j9a.J), Integer.valueOf(phc.x), Integer.valueOf(j9a.F), 32);
            case 6:
                return new s6e(0);
            case 7:
                return new s6e(0);
            case 8:
                k77[] k77VarArr = ProfileEditAdminPermissionsWidget.B0;
                return Boolean.valueOf(((kb5) ((jb5) z7b.a.getAccessor().d(jb5.class).getValue())).s());
            case 9:
                return (p8b) z7b.a.getAccessor().c(p8b.class);
            case 10:
                k77[] k77VarArr2 = ProfileInviteScreen.Y;
                return mnc.CHAT_INFO_INVITE_LINK;
            case 11:
                k77[] k77VarArr3 = ProfileScreen.H0;
                return mnc.CHAT_INFO;
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                return new l6b();
            case 13:
                return new q5b();
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                return new ocb();
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                return new PathInterpolator(0.0f, 0.0f, 0.2f, 1.0f);
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                k77[] k77VarArr4 = xyb.F0;
                return jue.a;
            case LangUtils.HASH_SEED /* 17 */:
                JSONObject jSONObject = new JSONObject();
                HashMap map = new HashMap();
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(next);
                    if (jSONObjectOptJSONObject != null) {
                        try {
                            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("emoji");
                            iu4 iu4Var = null;
                            iu4 iu4Var2 = (jSONObjectOptJSONObject2 == null || (strOptString = jSONObjectOptJSONObject2.optString("url")) == null) ? null : new iu4(jSONObjectOptJSONObject2, strOptString);
                            JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject.optJSONObject("reactionAction");
                            if (jSONObjectOptJSONObject3 != null && (strOptString2 = jSONObjectOptJSONObject3.optString("url")) != null) {
                                iu4Var = new iu4(jSONObjectOptJSONObject3, strOptString2);
                            }
                            ju4 ju4Var = new ju4(next, iu4Var2, iu4Var);
                            if (iu4Var2 != null || iu4Var != null) {
                                map.put(next, ju4Var);
                            }
                        } catch (Throwable th) {
                            th.printStackTrace();
                        }
                    }
                }
                return new ns7(map);
            case 18:
                return ((n3a) xv8.a.getDispatchers()).b();
            case 19:
                k77[] k77VarArr5 = RecordControlsWidget.m1;
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setShape(1);
                return gradientDrawable;
            case 20:
                k77[] k77VarArr6 = RecordControlsWidget.m1;
                GradientDrawable gradientDrawable2 = new GradientDrawable();
                gradientDrawable2.setShape(1);
                return gradientDrawable2;
            case 21:
                k77[] k77VarArr7 = RecordControlsWidget.m1;
                GradientDrawable gradientDrawable3 = new GradientDrawable();
                gradientDrawable3.setCornerRadius(dh4.c().getDisplayMetrics().density * 16.0f);
                return gradientDrawable3;
            case 22:
                k77[] k77VarArr8 = RecordControlsWidget.m1;
                GradientDrawable gradientDrawable4 = new GradientDrawable();
                gradientDrawable4.setShape(1);
                return gradientDrawable4;
            case 23:
                k77[] k77VarArr9 = RecordControlsWidget.m1;
                return new p85();
            case SavedMessagesIconDrawable.NORMAL_ICON_SIZE /* 24 */:
                k77[] k77VarArr10 = RecordControlsWidget.m1;
                return new PathInterpolator(0.25f, 0.1f, 0.25f, 1.0f);
            case 25:
                ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
                shapeDrawable.getPaint().setColor(704595023);
                return shapeDrawable;
            case 26:
                ShapeDrawable shapeDrawable2 = new ShapeDrawable(new OvalShape());
                shapeDrawable2.getPaint().setColor(-48049);
                return shapeDrawable2;
            case 27:
                return new RenderNode("blur");
            case 28:
                return new bg1(edc.END.a, edc.INCOMING.a, edc.BEEP.a, edc.CONNECTING.a, edc.CONNECTED.a, edc.BUSY.a);
            default:
                float f = dh4.c().getDisplayMetrics().density * 24.0f;
                return new float[]{f, f, f, f, f, f, f, f};
        }
    }
}
