package defpackage;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.Surface;
import android.view.View;
import androidx.core.graphics.drawable.IconCompat;
import java.util.Collection;
import java.util.Set;
import one.me.android.MainActivity;
import one.me.android.root.RootController;
import one.me.common.drawable.SavedMessagesIconDrawable;
import one.me.devmenu.server.ServerPortBottomSheet;
import one.me.profile.screens.invite.ProfileInviteScreen;
import one.me.profileedit.ProfileEditScreen;
import one.me.profileedit.screens.adminpermissions.ProfileEditAdminPermissionsWidget;
import one.me.profileedit.screens.changelink.ProfileChangeLinkScreen;
import one.me.sdk.uikit.common.button.OneMeButton;
import one.me.settings.privacy.ui.blacklist.SettingsBlacklistScreen;
import one.me.settings.privacy.ui.pincode.SetupPinCodeScreen;
import one.me.sharedata.ShareDataPickerScreen;
import org.apache.http.util.LangUtils;
import org.webrtc.PeerConnectionFactory;
import ru.ok.android.externcalls.sdk.record.RecordManager;
import ru.ok.onechat.reactions.ReactionsViewModel;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes2.dex */
public final /* synthetic */ class nya implements s16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ nya(zde zdeVar) {
        this.a = 25;
        this.b = una.B0;
        this.c = zdeVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.s16
    public final Object invoke() {
        long j;
        pec pecVarA;
        Cursor cursorO;
        long jE;
        long jD;
        jue jueVar = jue.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (this.a) {
            case 0:
                rya ryaVar = (rya) obj2;
                ryaVar.f.o1(ryaVar, rya.h[0], xs7.D(ryaVar.c, ((n3a) ((pae) obj)).a(), ru3.b, new pya(ryaVar, null)));
                return jueVar;
            case 1:
                ((ProfileChangeLinkScreen) ((t5b) ((cpf) obj2).Y)).o0().b.g(((b7) ((q8b) obj)).a);
                return jueVar;
            case 2:
                k77[] k77VarArr = ProfileChangeLinkScreen.z0;
                long j2 = ((Bundle) obj2).getLong("entity:id");
                ProfileChangeLinkScreen profileChangeLinkScreen = (ProfileChangeLinkScreen) obj;
                profileChangeLinkScreen.getClass();
                k77 k77Var = ProfileChangeLinkScreen.z0[1];
                return new pz1(j2, (d8b) profileChangeLinkScreen.b.a(profileChangeLinkScreen), profileChangeLinkScreen.m0());
            case 3:
                b7 b7Var = (b7) ((q8b) obj);
                long j3 = b7Var.a;
                boolean z = b7Var.b.o == d7d.o;
                ProfileEditAdminPermissionsWidget profileEditAdminPermissionsWidget = (ProfileEditAdminPermissionsWidget) ((w6b) ((mr5) obj2).Y);
                if (z) {
                    profileEditAdminPermissionsWidget.n0().w();
                } else {
                    q7b q7bVarN0 = profileEditAdminPermissionsWidget.n0();
                    k77[] k77VarArr2 = q7b.J0;
                    q7bVarN0.v(j3, false);
                }
                return jueVar;
            case 4:
                k77[] k77VarArr3 = ProfileEditScreen.C0;
                Parcelable parcelable = ((Bundle) obj).getParcelable("profile:type");
                if (parcelable != null) {
                    return new hab(((ProfileEditScreen) obj2).a, (d8b) parcelable);
                }
                throw new IllegalArgumentException("Required value was null.".toString());
            case 5:
                ((ProfileEditScreen) ((u9b) ((cpf) obj2).Y)).m0().b.a(((b7) ((q8b) obj)).a);
                return jueVar;
            case 6:
                ubb ubbVarL0 = ((ProfileInviteScreen) ((hbb) obj2).X).l0();
                ubbVarL0.getClass();
                int i = j8a.P;
                int i2 = ((jcb) ((ncb) obj)).a;
                l05 l05Var = ubbVarL0.F0;
                if (i2 == i) {
                    String strS = ubbVarL0.s();
                    if (strS != null) {
                        taf.o(l05Var, new cbb(strS));
                    }
                } else if (i2 == j8a.O) {
                    String strS2 = ubbVarL0.s();
                    if (strS2 != null) {
                        taf.o(l05Var, new bbb(strS2));
                    }
                } else if (i2 == j8a.M) {
                    kdb.c.getClass();
                    rf0.j(wn6.k(new StringBuilder(":profile/edit/link?id="), ubbVarL0.b, "&type=local_chat&flow=edit"), l05Var);
                }
                return jueVar;
            case 7:
                ((s16) obj2).invoke();
                return Boolean.valueOf(((xyb) obj).isLaidOut());
            case 8:
                final t97 t97Var = (t97) obj2;
                final ReactionsViewModel reactionsViewModel = (ReactionsViewModel) obj;
                return new qf3() { // from class: a0c
                    @Override // defpackage.qf3
                    public final void accept(Object obj3) {
                        Collection collection = (Collection) obj3;
                        n86 n86Var = (n86) t97Var.getValue();
                        i22 i22VarI = reactionsViewModel.i();
                        if (i22VarI == null) {
                            throw new IllegalArgumentException("Required value was null.".toString());
                        }
                        n86Var.a(i22VarI, collection);
                    }
                };
            case 9:
                xdc xdcVar = (xdc) obj2;
                long jA = ((aqc) xdcVar.e.getValue()).a();
                o62 o62Var = (o62) obj;
                boolean zF = o62Var.f(jA);
                r7e r7eVar = xdcVar.c;
                if (zF) {
                    pkc pkcVar = (pkc) r7eVar.getValue();
                    pkcVar.getClass();
                    pecVarA = pec.a(1, "SELECT chat_id FROM saved_msg_chat WHERE user_id = ?");
                    pecVarA.j(1, jA);
                    aec aecVar = pkcVar.a;
                    aecVar.b();
                    cursorO = aecVar.o(pecVarA, null);
                    try {
                        jE = cursorO.moveToFirst() ? cursorO.getLong(0) : 0L;
                    } finally {
                    }
                } else {
                    long j4 = o62Var.a;
                    if (j4 == 0) {
                        long j5 = o62Var.l;
                        if (j5 != 0) {
                            yp2 yp2VarC = xdcVar.c();
                            yp2VarC.getClass();
                            pecVarA = pec.a(1, "SELECT id FROM chats WHERE cid = ?");
                            pecVarA.j(1, j5);
                            aec aecVar2 = yp2VarC.a;
                            aecVar2.b();
                            cursorO = aecVar2.o(pecVarA, null);
                            try {
                                long j6 = cursorO.moveToFirst() ? cursorO.getLong(0) : 0L;
                                cursorO.close();
                                pecVarA.m();
                                j = j6;
                            } finally {
                            }
                        } else {
                            j = 0;
                        }
                        jD = xdcVar.c().d(new o72(j, o62Var.a, o62Var, o62Var.a().e, pfa.n(((cw8) xdcVar.d.getValue()).k(o62Var.j), o62Var), o62Var.l), ((l16) xdcVar.f.getValue()).a);
                        if (zF && j == 0) {
                            ((pkc) r7eVar.getValue()).a(jA, jD);
                        }
                        return Long.valueOf(jD);
                    }
                    jE = xdcVar.c().e(j4);
                }
                j = jE;
                jD = xdcVar.c().d(new o72(j, o62Var.a, o62Var, o62Var.a().e, pfa.n(((cw8) xdcVar.d.getValue()).k(o62Var.j), o62Var), o62Var.l), ((l16) xdcVar.f.getValue()).a);
                if (zF) {
                    ((pkc) r7eVar.getValue()).a(jA, jD);
                }
                return Long.valueOf(jD);
            case 10:
                a06.v((Activity) obj2, (Intent) obj);
                return jueVar;
            case 11:
                Activity activity = (Activity) obj2;
                if (((efc) activity).getZ0()) {
                    a06.h((RootController) obj);
                }
                a06.v(activity, activity.getIntent());
                return jueVar;
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                ((py0) ((vx0) ((doc) obj2).c.getValue())).C0.g(new ib(((RecordManager.StopParams) obj).getRemoveRecord()));
                return jueVar;
            case 13:
                TextPaint textPaint = new TextPaint();
                wxc wxcVar = (wxc) obj;
                ((nge) obj2).a(textPaint, wxcVar.a.getResources().getDisplayMetrics(), (yq4) wxcVar.f.getValue());
                return textPaint;
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                k77[] k77VarArr4 = ServerPortBottomSheet.F0;
                bm3.r((OneMeButton) obj2);
                ((ServerPortBottomSheet) obj).r0(true);
                return jueVar;
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                sn0 sn0Var = (sn0) ((pg7) obj);
                k77[] k77VarArr5 = SettingsBlacklistScreen.Z;
                k6d k6dVarL0 = ((SettingsBlacklistScreen) ((x3a) obj2).b).l0();
                k6dVarL0.getClass();
                Bundle bundle = new Bundle(0);
                bundle.putLong("user_unblock_id", sn0Var.a);
                taf.o(k6dVarL0.C0, new v5d(new jge(xaa.b, cs.g0(new Object[]{sn0Var.c})), p23.B(new u5d(new hge(xaa.c), vaa.d, true), new u5d(new hge(xaa.a), vaa.e, false)), null, bundle, 4));
                return jueVar;
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                int i3 = SetupPinCodeScreen.o;
                bm3.r((hva) obj2);
                ex9 onBackPressedDispatcher = ((SetupPinCodeScreen) obj).getOnBackPressedDispatcher();
                if (onBackPressedDispatcher != null) {
                    onBackPressedDispatcher.d();
                }
                return jueVar;
            case LangUtils.HASH_SEED /* 17 */:
                k77[] k77VarArr6 = ShareDataPickerScreen.H0;
                ShareDataPickerScreen shareDataPickerScreen = (ShareDataPickerScreen) obj2;
                ((zad) shareDataPickerScreen.u0().c).k.K(4);
                ek8.g((View) obj, ShareDataPickerScreen.I0, null);
                shareDataPickerScreen.w0().setLeftIcon(phc.Z0);
                return jueVar;
            case 18:
                k77[] k77VarArr7 = ShareDataPickerScreen.H0;
                ShareDataPickerScreen shareDataPickerScreen2 = (ShareDataPickerScreen) obj2;
                zad zadVar = (zad) shareDataPickerScreen2.u0().c;
                CharSequence text = ((jq8) obj).getText();
                Set set = (Set) shareDataPickerScreen2.u0().Z.a.getValue();
                zadVar.getClass();
                if (!set.isEmpty() && !zadVar.m) {
                    zadVar.m = true;
                    ou3 ou3Var = zadVar.l;
                    if (ou3Var != null) {
                        xs7.D(ou3Var, sk9.a.plus(((n3a) ((pae) zadVar.d.getValue())).a()), ru3.c, new yad(zadVar, text, null));
                    }
                    zadVar.i.g(abd.a);
                }
                return jueVar;
            case 19:
                rad radVar = (rad) obj;
                ((ubd) obj2).w0.invoke(new vv8(radVar.g, radVar));
                return jueVar;
            case 20:
                Context context = ((ydd) obj2).a;
                ActivityManager activityManager = (ActivityManager) hq3.b(context, ActivityManager.class);
                Integer numValueOf = activityManager != null ? Integer.valueOf(activityManager.getLauncherLargeIconSize()) : null;
                int i4 = l9a.j;
                km4.y0.n(context).g();
                Drawable drawableQ = js.q(i4, -16745729, context);
                Bitmap bitmapE = d8.E(drawableQ, numValueOf != null ? numValueOf.intValue() : drawableQ.getIntrinsicWidth(), numValueOf != null ? numValueOf.intValue() : drawableQ.getIntrinsicHeight());
                String string = context.getString(zub.shortcut_id_create_chat);
                sdd sddVar = new sdd();
                sddVar.a = context;
                sddVar.b = string;
                sddVar.d = context.getString(cic.X2);
                sddVar.f = IconCompat.b(bitmapE);
                sr7.c.getClass();
                t97 t97Var2 = (t97) obj;
                String str = ((gg7) ((al) t97Var2.getValue())).b;
                String str2 = ((gg7) ((al) t97Var2.getValue())).e;
                Intent intent = new Intent(context, (Class<?>) MainActivity.class);
                intent.setAction("CUSTOM_DEEP_LINK");
                intent.setData(Uri.parse(str + "://" + str2 + "/:start-conversation"));
                sddVar.c = new Intent[]{intent};
                if (TextUtils.isEmpty(sddVar.d)) {
                    throw new IllegalArgumentException("Shortcut must have a non-empty label");
                }
                Intent[] intentArr = sddVar.c;
                if (intentArr == null || intentArr.length == 0) {
                    throw new IllegalArgumentException("Shortcut must have an intent");
                }
                return sddVar;
            case 21:
                Object obj3 = ((l7c) obj2).a;
                wia wiaVar = oed.b;
                if (hhd.f(obj3, wiaVar != null ? (gba) wiaVar.b : null)) {
                    oed.b = null;
                }
                ((s16) obj).invoke();
                return jueVar;
            case 22:
                hud hudVar = (hud) ((rq3) obj2).M0;
                if (hudVar != null) {
                    ((fwd) obj).f(hudVar);
                }
                return jueVar;
            case 23:
                ((s16) obj2).invoke();
                ((j8e) ((a7e) obj)).y();
                return jueVar;
            case SavedMessagesIconDrawable.NORMAL_ICON_SIZE /* 24 */:
                cn0 cn0Var = (cn0) ((t97) obj2).getValue();
                Drawable drawableB = gq3.b(((c7e) obj).Z, phc.P1);
                if (drawableB == null) {
                    throw new IllegalArgumentException("Required value was null.".toString());
                }
                Bitmap bitmap = (Bitmap) cn0Var.get(drawableB.getIntrinsicHeight() * drawableB.getIntrinsicWidth() * 4);
                bitmap.reconfigure(drawableB.getIntrinsicWidth(), drawableB.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(bitmap);
                drawableB.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
                drawableB.draw(canvas);
                return bitmap;
            case 25:
                StringBuilder sb = new StringBuilder("Cancelling task of type=");
                sb.append((una) obj2);
                sb.append(", task=");
                zde zdeVar = (zde) obj;
                sb.append(zdeVar.f.getClass().getName());
                sb.append(", id=");
                sb.append(zdeVar.a);
                sb.append(", status=");
                sb.append(zdeVar.b);
                return sb.toString();
            case 26:
                return ((xr0) ((t97) obj2).getValue()).a(((fle) obj).a);
            case 27:
                h6f h6fVar = (h6f) obj;
                q4e q4eVar = (q4e) obj2;
                Surface surfaceD = q4eVar.d(h6fVar.X, new f6f(h6fVar, q4eVar));
                s6f s6fVar = h6fVar.y0;
                if (s6fVar == null) {
                    throw new IllegalArgumentException("Required value was null.".toString());
                }
                s6fVar.p(surfaceD);
                h6fVar.Z.put(q4eVar, surfaceD);
                return jueVar;
            default:
                kmf kmfVar = (kmf) obj2;
                long jS = ((lqc) kmfVar.Z).s();
                uif uifVar = uif.a;
                return new zgf(jS, kmfVar.b, kmfVar.a, (Context) uifVar.getAccessor().c(Context.class), new t0c(kmfVar.K0), uifVar.getAccessor().d(xff.class), (t97) obj);
        }
    }

    public /* synthetic */ nya(Object obj, int i, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }
}
