package defpackage;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.FragmentWrapperWidget;
import java.util.HashSet;
import one.me.chats.picker.contacts.ContactsPickerScreen;
import one.me.folders.picker.FolderMemberPickerScreen;
import ru.ok.messages.location.FrgLocationMap;
import ru.ok.messages.media.attaches.ActAttachesView;

/* loaded from: classes2.dex */
public final class b98 implements z24 {
    public final /* synthetic */ int a;
    public final g34 b;

    public b98(int i) {
        this.a = i;
        switch (i) {
            case 1:
                this.b = cs5.b;
                break;
            case 2:
                this.b = ut6.b;
                break;
            case 3:
                this.b = va7.b;
                break;
            case 4:
                this.b = era.b;
                break;
            default:
                this.b = c98.b;
                break;
        }
    }

    @Override // defpackage.z24
    public final g34 a() {
        switch (this.a) {
            case 0:
                return (c98) this.b;
            case 1:
                return (cs5) this.b;
            case 2:
                return (ut6) this.b;
            case 3:
                return (va7) this.b;
            default:
                return (era) this.b;
        }
    }

    @Override // defpackage.z24
    public final j34 b(String str, c34 c34Var, Bundle bundle) {
        i34 q63Var;
        i34 i34Var;
        i34 q62Var;
        i34 i34Var2;
        i34 i34Var3;
        h34 h34Var;
        i34 q62Var2;
        switch (this.a) {
            case 0:
                if (!((c98) this.b).a.contains(c34Var)) {
                    return null;
                }
                c98.b.getClass();
                if (c34Var.equals(c98.c)) {
                    return new j34(str, c34Var, bundle, 1, null, new i(23), 16);
                }
                udd.s(b98.class.getName(), "invalid route " + c34Var, new IllegalArgumentException("invalid route " + c34Var));
                return null;
            case 1:
                if (!((cs5) this.b).a.contains(c34Var)) {
                    return null;
                }
                cs5.b.getClass();
                if (c34Var.equals(cs5.c)) {
                    q62Var = new i(17);
                } else {
                    if (!c34Var.equals(cs5.e)) {
                        if (c34Var.equals(cs5.f)) {
                            Long lT0 = x87.t0("chat_id", bundle);
                            q63Var = new q63(lT0 != null ? lT0.longValue() : 0L, 1);
                        } else {
                            if (c34Var.equals(cs5.h)) {
                                final String string = bundle.getString("folder_id");
                                if (string == null) {
                                    string = "";
                                }
                                String string2 = bundle.getString("tag");
                                final String str2 = string2 != null ? string2 : "";
                                final long[] jArrU0 = x87.u0("members_ids", bundle);
                                i34Var = new i34() { // from class: mp5
                                    @Override // defpackage.i34
                                    public final Object a() {
                                        return new FolderMemberPickerScreen(string, str2, jArrU0);
                                    }
                                };
                                return new j34(str, c34Var, bundle, 0, null, i34Var, 24);
                            }
                            if (c34Var.equals(cs5.d)) {
                                q62Var = new q62(bundle, 4);
                            } else {
                                if (!c34Var.equals(cs5.g)) {
                                    return null;
                                }
                                q63Var = new q63(x87.E0("id", bundle), 2);
                            }
                        }
                        i34Var = q63Var;
                        return new j34(str, c34Var, bundle, 0, null, i34Var, 24);
                    }
                    q62Var = new q62(bundle, 3);
                }
                i34Var = q62Var;
                return new j34(str, c34Var, bundle, 0, null, i34Var, 24);
            case 2:
                if (!((ut6) this.b).a.contains(c34Var)) {
                    return null;
                }
                ut6.b.getClass();
                if (c34Var.equals(ut6.c)) {
                    return new j34(str, c34Var, bundle, 1, new h34(new fs5(14), new fs5(15)), new i(18));
                }
                throw new IllegalStateException(hr1.f("invalid route ", c34Var));
            case 3:
                if (!((va7) this.b).a.contains(c34Var)) {
                    return null;
                }
                int i = 1;
                if (c34Var.equals(va7.c)) {
                    final dm7 dm7Var = new dm7(x87.C0("lat", bundle), x87.C0("lon", bundle));
                    String string3 = bundle.getString("z");
                    Float fValueOf = string3 != null ? Float.valueOf(Float.parseFloat(string3)) : null;
                    final float fFloatValue = fValueOf != null ? fValueOf.floatValue() : 0.0f;
                    Long lT02 = x87.t0("chat_id", bundle);
                    final long jLongValue = lT02 != null ? lT02.longValue() : 0L;
                    Long lT03 = x87.t0("msg_id", bundle);
                    final long jLongValue2 = lT03 != null ? lT03.longValue() : 0L;
                    final Long lT04 = x87.t0("sender_id", bundle);
                    i34Var3 = new i34() { // from class: ua7
                        @Override // defpackage.i34
                        public final Object a() {
                            return new FragmentWrapperWidget(2050629066, FrgLocationMap.class, "ru.ok.messages.location.FrgLocationMap", jjd.j(new wia("ru.ok.tamtam.extra.CHAT_ID", Long.valueOf(jLongValue)), new wia("ru.ok.tamtam.extra.MESSAGE_ID", Long.valueOf(jLongValue2)), new wia("ru.ok.tamtam.extra.LOCATION", dm7Var), new wia("ru.ok.tamtam.extra.ZOOM", Float.valueOf(fFloatValue)), new wia("ru.ok.tamtam.extra.CONTACT_ID", lT04)));
                        }
                    };
                } else {
                    if (!c34Var.equals(va7.d)) {
                        if (!c34Var.equals(va7.e)) {
                            throw new IllegalStateException(hr1.f("unknown route ", c34Var));
                        }
                        final String strG0 = x87.G0("attachment_id", bundle);
                        final xm8 xm8Var = ((nr8) bundle.getParcelable("message")).a;
                        Boolean boolS0 = x87.s0("single_attach", bundle);
                        final boolean zBooleanValue = boolS0 != null ? boolS0.booleanValue() : true;
                        Boolean boolS02 = x87.s0("desc_order", bundle);
                        final boolean zBooleanValue2 = boolS02 != null ? boolS02.booleanValue() : false;
                        Boolean boolS03 = x87.s0("start_auto_play", bundle);
                        final boolean zBooleanValue3 = boolS03 != null ? boolS03.booleanValue() : true;
                        Boolean boolS04 = x87.s0("cast_enabled", bundle);
                        final boolean zBooleanValue4 = boolS04 != null ? boolS04.booleanValue() : true;
                        i34Var2 = new i34() { // from class: ra7
                            @Override // defpackage.i34
                            public final Object a() {
                                final xm8 xm8Var2 = xm8Var;
                                final String str3 = strG0;
                                final boolean z = zBooleanValue2;
                                final boolean z2 = zBooleanValue;
                                final boolean z3 = zBooleanValue3;
                                final boolean z4 = zBooleanValue4;
                                return new e8() { // from class: ta7
                                    @Override // defpackage.e8
                                    public final void a(sgc sgcVar) {
                                        v00 v00Var;
                                        o10 o10Var;
                                        Activity activityC = jjd.C(sgcVar);
                                        xm8 xm8Var3 = xm8Var2;
                                        long j = xm8Var3.a.x0;
                                        HashSet hashSet = ActAttachesView.D1;
                                        Intent intent = new Intent(activityC, (Class<?>) ActAttachesView.class);
                                        intent.putExtra("ru.ok.tamtam.extra.CHAT_ID", j);
                                        String str4 = str3;
                                        intent.putExtra("ru.ok.tamtam.extra.START_LOCAL_ID", str4);
                                        intent.putExtra("ru.ok.tamtam.extra.START_MESSAGE", new nr8(xm8Var3));
                                        intent.putExtra("ru.ok.tamtam.extra.DESC_ORDER", z);
                                        vo8 vo8Var = xm8Var3.a;
                                        intent.putExtra("ru.ok.tamtam.extra.SINGLE_ATTACH", vo8Var.r() ? true : z2);
                                        if (z3) {
                                            intent.putExtra("ru.ok.tamtam.extra.PLAY_VIDEO_ID", str4);
                                        }
                                        intent.putExtra("ru.ok.tamtam.extra.CAST_ENABLED", z4);
                                        jj7 jj7Var = vo8Var.D0;
                                        if (jj7Var.v() > 0) {
                                            int i2 = 0;
                                            while (true) {
                                                if (i2 >= jj7Var.v()) {
                                                    break;
                                                }
                                                o10 o10VarU = jj7Var.u(i2);
                                                if (o10VarU.g()) {
                                                    f10 f10Var = o10VarU.g;
                                                    if (f10Var.a()) {
                                                        o10VarU = f10Var.g;
                                                    }
                                                }
                                                boolean zF = o10VarU.f();
                                                String strA = o10VarU.r;
                                                if (zF) {
                                                    a10 a10Var = o10VarU.b;
                                                    if (!a10Var.X && o10VarU.q.equals(str4)) {
                                                        if (r1g.p(strA)) {
                                                            strA = a10Var.a();
                                                        }
                                                        Uri uriR = mg5.r(strA);
                                                        if (uriR != null) {
                                                            fr6 fr6VarU = a06.u();
                                                            ur6 ur6VarD = ur6.d(uriR);
                                                            ur6VarD.d = z3d.A(activityC, o10VarU, false);
                                                            fr6VarU.f(ur6VarD.a(), null);
                                                        }
                                                    }
                                                }
                                                if (o10VarU.i()) {
                                                    a06.u().f(tr6.a(mg5.r(o10VarU.d.d)), null);
                                                } else if (o10VarU.c() && (o10Var = (v00Var = o10VarU.j).d) != null) {
                                                    if (!o10Var.f()) {
                                                        o10 o10Var2 = v00Var.d;
                                                        strA = o10Var2.i() ? o10Var2.d.d : null;
                                                    }
                                                    if (!r1g.p(strA)) {
                                                        a06.u().f(tr6.a(at7.x(strA)), null);
                                                    }
                                                }
                                                i2++;
                                            }
                                        }
                                        intent.putExtra("ru.ok.tamtam.extra.COMPAT_MODE", true);
                                        intent.putExtra("ru.ok.tamtam.extra.START_COMPAT_VIDEO", true);
                                        jjd.C(sgcVar).startActivity(intent);
                                    }
                                };
                            }
                        };
                        i = 3;
                        return new j34(str, c34Var, bundle, i, null, i34Var2, 16);
                    }
                    final int iD0 = x87.D0("request_code", bundle);
                    Long lT05 = x87.t0("chat_id", bundle);
                    final long jLongValue3 = lT05 != null ? lT05.longValue() : 0L;
                    i34Var3 = new i34() { // from class: sa7
                        @Override // defpackage.i34
                        public final Object a() {
                            return new FragmentWrapperWidget(2050629066, FrgLocationMap.class, "ru.ok.messages.location.FrgLocationMap", jjd.j(new wia("ru.ok.tamtam.extra.REQUEST_CODE", Integer.valueOf(iD0)), new wia("ru.ok.tamtam.extra.CHAT_ID", Long.valueOf(jLongValue3))));
                        }
                    };
                }
                i34Var2 = i34Var3;
                return new j34(str, c34Var, bundle, i, null, i34Var2, 16);
            default:
                if (!((era) this.b).a.contains(c34Var)) {
                    return null;
                }
                h34 h34Var2 = h34.c;
                if (c34Var.equals(era.c)) {
                    h34Var = h34Var2;
                    q62Var2 = new q62(bundle, 7);
                } else {
                    if (!c34Var.equals(era.d)) {
                        throw new IllegalStateException(hr1.f("invalid route ", c34Var));
                    }
                    h34 h34Var3 = new h34(new qga(5), new qga(6));
                    final int iD02 = x87.D0("request_code", bundle);
                    h34Var = h34Var3;
                    q62Var2 = new i34() { // from class: dra
                        @Override // defpackage.i34
                        public final Object a() {
                            return new ContactsPickerScreen(iD02);
                        }
                    };
                }
                return new j34(str, c34Var, bundle, 1, h34Var, q62Var2);
        }
    }
}
