package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import one.me.calls.ui.bottomsheet.exit.RecordExitBottomSheet;
import one.me.calls.ui.bottomsheet.raisehand.RaiseHandActionBottomSheet;
import one.me.contactlist.ContactListWidget;
import one.me.keyboardmedia.stickers.KeyboardStickersWidget;
import one.me.profile.ProfileScreen;
import one.me.profile.screens.avatars.ContactAvatarsScreen;
import one.me.profile.screens.invite.ProfileInviteScreen;
import one.me.profile.screens.media.ChatMediaTabWidget;
import one.me.profileedit.screens.memberpermissions.ProfileMemberPermissionsScreen;
import one.me.webapp.settings.WebAppSettingsScreen;

/* loaded from: classes2.dex */
public final /* synthetic */ class fe2 implements s16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Bundle b;

    public /* synthetic */ fe2(Bundle bundle, int i) {
        this.a = i;
        this.b = bundle;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [mg3] */
    @Override // defpackage.s16
    public final Object invoke() {
        lg3 lg3Var;
        lg3 mg3Var;
        ql3 ql3Var = ql3.b;
        ql3 ql3VarValueOf = null;
        ql3 ql3VarValueOf2 = null;
        Bundle bundle = this.b;
        switch (this.a) {
            case 0:
                k77[] k77VarArr = ChatMediaTabWidget.A0;
                return new ee2(bundle.getLong("chat_id"));
            case 1:
                k77[] k77VarArr2 = ContactAvatarsScreen.D0;
                long j = bundle.getLong("EXTRA_CONTACT_ID");
                yj3 yj3Var = (yj3) ((Parcelable) ek8.E(bundle, "EXTRA_CONTACT_INFO", yj3.class));
                if (j != 0) {
                    lg3Var = new lg3(j);
                } else {
                    if (yj3Var != null) {
                        uj3 uj3Var = yj3Var.a;
                        if (uj3Var == null) {
                            throw new IllegalStateException("Required value was null.".toString());
                        }
                        mg3Var = new mg3(uj3Var);
                        i6b i6bVar = i6b.a;
                        return new bh3(mg3Var, i6bVar.e(), i6bVar.b(), i6bVar.h(), i6bVar.getAccessor().d(g15.class), i6bVar.f());
                    }
                    lg3Var = new lg3(0L);
                }
                mg3Var = lg3Var;
                i6b i6bVar2 = i6b.a;
                return new bh3(mg3Var, i6bVar2.e(), i6bVar2.b(), i6bVar2.h(), i6bVar2.getAccessor().d(g15.class), i6bVar2.f());
            case 2:
                k77[] k77VarArr3 = ContactListWidget.S0;
                String string = bundle != null ? bundle.getString("contact_screen_open_mode") : null;
                try {
                    ql3VarValueOf = ql3.valueOf(string != null ? string : "");
                } catch (IllegalArgumentException unused) {
                }
                ql3 ql3Var2 = ql3VarValueOf == null ? ql3Var : ql3VarValueOf;
                co3 co3Var = co3.a;
                return new kl3(ql3Var2, co3Var.getAccessor().d(Context.class), (ok3) co3Var.getAccessor().c(ok3.class), co3Var.getAccessor().d(vs7.class), (pae) co3Var.getAccessor().c(pae.class), co3Var.getAccessor().d(gsc.class), co3Var.getAccessor().d(wf3.class), co3Var.getAccessor().d(ap3.class), co3Var.getAccessor().d(bv2.class), co3Var.getAccessor().d(ch3.class), co3Var.getAccessor().d(mn3.class), co3Var.getAccessor().d(xf3.class), co3Var.getAccessor().d(cn3.class), co3Var.getAccessor().d(g5e.class), co3Var.getAccessor().d(xzc.class));
            case 3:
                k77[] k77VarArr4 = ContactListWidget.S0;
                String string2 = bundle != null ? bundle.getString("contact_screen_open_mode") : null;
                try {
                    ql3VarValueOf2 = ql3.valueOf(string2 != null ? string2 : "");
                } catch (IllegalArgumentException unused2) {
                }
                if (ql3VarValueOf2 != null) {
                    ql3Var = ql3VarValueOf2;
                }
                return Boolean.valueOf(ql3Var == ql3.a);
            case 4:
                k77[] k77VarArr5 = KeyboardStickersWidget.x0;
                bundle.getLong("arg_key_chat_id");
                t77 t77Var = t77.a;
                pae paeVar = (pae) t77Var.getAccessor().c(pae.class);
                r7e r7eVarD = t77Var.getAccessor().d(zsd.class);
                r7e r7eVarD2 = t77Var.getAccessor().d(v2c.class);
                r7e r7eVarD3 = t77Var.getAccessor().d(fa5.class);
                r7e r7eVarD4 = t77Var.getAccessor().d(l95.class);
                t77Var.getAccessor().d(luf.class);
                return new lyd(paeVar, r7eVarD, r7eVarD2, r7eVarD3, r7eVarD4, new r7e(new fs5(28)), t77Var.getAccessor().d(jb5.class));
            case 5:
                k77[] k77VarArr6 = ProfileInviteScreen.Y;
                long j2 = bundle.getLong("id");
                i6b i6bVar3 = i6b.a;
                return new ubb(j2, i6bVar3.getAccessor().d(ed3.class), i6bVar3.c(), i6bVar3.f(), i6bVar3.b(), i6bVar3.getAccessor().d(ng0.class), i6bVar3.g(), i6bVar3.d());
            case 6:
                int i = ProfileMemberPermissionsScreen.o;
                long j3 = bundle.getLong("id");
                z7b z7bVar = z7b.a;
                return new jdb(j3, z7bVar.c(), z7bVar.d(), z7bVar.b(), z7bVar.getAccessor().d(ng0.class), z7bVar.getAccessor().d(ed3.class), z7bVar.getAccessor().d(hba.class), z7bVar.getAccessor().d(jb5.class));
            case 7:
                k77[] k77VarArr7 = ProfileScreen.H0;
                long j4 = bundle.getLong("profile:id");
                Object objE = ek8.E(bundle, "profile:id_type", r6b.class);
                if (objE != null) {
                    return new fgb(j4, (r6b) ((Parcelable) objE), bundle.getBoolean("profile:opened_from_dialog"));
                }
                throw new IllegalArgumentException(wn6.i("No value passed for key profile:id_type of type ", r6b.class.getSimpleName(), " in bundle").toString());
            case 8:
                k77[] k77VarArr8 = RaiseHandActionBottomSheet.F0;
                le1 le1Var = (le1) bundle.getParcelable("opponent_id");
                if (le1Var == null) {
                    le1Var = le1.c;
                }
                return new fxb(le1Var, bh1.a.b());
            case 9:
                k77[] k77VarArr9 = RecordExitBottomSheet.K0;
                y4c y4cVarValueOf = y4c.valueOf(bundle.getString("open_type", "UNDEFINE"));
                bh1 bh1Var = bh1.a;
                r7e r7eVarD5 = bh1Var.getAccessor().d(boc.class);
                r7e r7eVarD6 = bh1Var.getAccessor().d(xk1.class);
                return new h5c(y4cVarValueOf, bundle.containsKey("admin_record_settings") ? Boolean.valueOf(bundle.getBoolean("admin_record_settings")) : null, bh1Var.b(), r7eVarD6, r7eVarD5, bh1Var.getAccessor().d(vx0.class));
            default:
                k77[] k77VarArr10 = WebAppSettingsScreen.w0;
                return new anf(((lqc) ((f03) uif.a.getAccessor().c(f03.class))).s(), bundle.getLong("bot_id_arg"));
        }
    }
}
