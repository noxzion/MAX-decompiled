package defpackage;

import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes2.dex */
public final class f74 extends kz4 {
    public final /* synthetic */ int o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f74(aec aecVar, int i) {
        super(aecVar);
        this.o = i;
    }

    @Override // defpackage.kz4
    public final void A(yz5 yz5Var, Object obj) throws Throwable {
        switch (this.o) {
            case 0:
                hr1.r(obj);
                throw null;
            case 1:
                hr1.r(obj);
                throw null;
            case 2:
                hr1.r(obj);
                throw null;
            case 3:
                joa joaVar = (joa) obj;
                yz5Var.j(1, joaVar.a);
                yz5Var.j(2, joaVar.b);
                yz5Var.j(3, joaVar.c);
                String str = joaVar.d;
                if (str == null) {
                    yz5Var.W(4);
                } else {
                    yz5Var.f(4, str);
                }
                yz5Var.j(5, joaVar.e);
                String str2 = joaVar.f;
                if (str2 == null) {
                    yz5Var.W(6);
                } else {
                    yz5Var.f(6, str2);
                }
                String str3 = joaVar.g;
                if (str3 == null) {
                    yz5Var.W(7);
                } else {
                    yz5Var.f(7, str3);
                }
                String str4 = joaVar.h;
                if (str4 == null) {
                    yz5Var.W(8);
                } else {
                    yz5Var.f(8, str4);
                }
                String str5 = joaVar.i;
                if (str5 == null) {
                    yz5Var.W(9);
                } else {
                    yz5Var.f(9, str5);
                }
                yz5Var.j(10, hr1.t(joaVar.j));
                yz5Var.j(11, joaVar.a);
                return;
            case 4:
                yz5Var.j(1, ((c2c) obj).a);
                return;
            case 5:
                hdc hdcVar = (hdc) obj;
                String str6 = hdcVar.a;
                if (str6 == null) {
                    yz5Var.W(1);
                } else {
                    yz5Var.f(1, str6);
                }
                String str7 = hdcVar.b;
                if (str7 == null) {
                    yz5Var.W(2);
                } else {
                    yz5Var.f(2, str7);
                }
                String str8 = hdcVar.c;
                if (str8 == null) {
                    yz5Var.W(3);
                } else {
                    yz5Var.f(3, str8);
                }
                yz5Var.j(4, hdcVar.d);
                yz5Var.f(5, kjd.s(hdcVar.e));
                yz5Var.j(6, hdcVar.f ? 1L : 0L);
                yz5Var.j(7, hdcVar.g ? 1L : 0L);
                List list = hdcVar.h;
                byte[] bArrB = list != null ? gp8.b(list) : null;
                if (bArrB == null) {
                    yz5Var.W(8);
                } else {
                    yz5Var.k(8, bArrB);
                }
                Long l = hdcVar.i;
                if (l == null) {
                    yz5Var.W(9);
                } else {
                    yz5Var.j(9, l.longValue());
                }
                Map map = hdcVar.j;
                byte[] byteArray = map != null ? gr8.toByteArray(z3d.o(map)) : null;
                if (byteArray == null) {
                    yz5Var.W(10);
                } else {
                    yz5Var.k(10, byteArray);
                }
                List list2 = hdcVar.k;
                byte[] byteArray2 = list2 != null ? gr8.toByteArray(z3d.q(list2)) : null;
                if (byteArray2 == null) {
                    yz5Var.W(11);
                } else {
                    yz5Var.k(11, byteArray2);
                }
                Set set = hdcVar.l;
                byte[] byteArray3 = set != null ? gr8.toByteArray(z3d.p(set)) : null;
                if (byteArray3 == null) {
                    yz5Var.W(12);
                } else {
                    yz5Var.k(12, byteArray3);
                }
                yz5Var.j(13, hdcVar.m ? 1L : 0L);
                String str9 = hdcVar.a;
                if (str9 == null) {
                    yz5Var.W(14);
                    return;
                } else {
                    yz5Var.f(14, str9);
                    return;
                }
            case 6:
                ahf ahfVar = (ahf) obj;
                yz5Var.j(1, ahfVar.a);
                yz5Var.j(2, ahfVar.b);
                yz5Var.j(3, ahfVar.c);
                String str10 = ahfVar.d;
                if (str10 == null) {
                    yz5Var.W(4);
                } else {
                    yz5Var.f(4, str10);
                }
                yz5Var.j(5, ahfVar.e ? 1L : 0L);
                yz5Var.j(6, ahfVar.f ? 1L : 0L);
                yz5Var.j(7, ahfVar.a);
                return;
            default:
                ztf ztfVar = (ztf) obj;
                String str11 = ztfVar.a;
                if (str11 == null) {
                    yz5Var.W(1);
                } else {
                    yz5Var.f(1, str11);
                }
                yz5Var.j(2, wx3.G(ztfVar.b));
                String str12 = ztfVar.c;
                if (str12 == null) {
                    yz5Var.W(3);
                } else {
                    yz5Var.f(3, str12);
                }
                String str13 = ztfVar.d;
                if (str13 == null) {
                    yz5Var.W(4);
                } else {
                    yz5Var.f(4, str13);
                }
                byte[] bArrF = zy3.f(ztfVar.e);
                if (bArrF == null) {
                    yz5Var.W(5);
                } else {
                    yz5Var.k(5, bArrF);
                }
                byte[] bArrF2 = zy3.f(ztfVar.f);
                if (bArrF2 == null) {
                    yz5Var.W(6);
                } else {
                    yz5Var.k(6, bArrF2);
                }
                yz5Var.j(7, ztfVar.g);
                yz5Var.j(8, ztfVar.h);
                yz5Var.j(9, ztfVar.i);
                yz5Var.j(10, ztfVar.k);
                yz5Var.j(11, wx3.a(ztfVar.l));
                yz5Var.j(12, ztfVar.m);
                yz5Var.j(13, ztfVar.n);
                yz5Var.j(14, ztfVar.o);
                yz5Var.j(15, ztfVar.p);
                yz5Var.j(16, ztfVar.q ? 1L : 0L);
                yz5Var.j(17, wx3.A(ztfVar.r));
                yz5Var.j(18, ztfVar.s);
                yz5Var.j(19, ztfVar.t);
                if3 if3Var = ztfVar.j;
                if (if3Var != null) {
                    yz5Var.j(20, wx3.x(if3Var.a));
                    yz5Var.j(21, if3Var.b ? 1L : 0L);
                    yz5Var.j(22, if3Var.c ? 1L : 0L);
                    yz5Var.j(23, if3Var.d ? 1L : 0L);
                    yz5Var.j(24, if3Var.e ? 1L : 0L);
                    yz5Var.j(25, if3Var.f);
                    yz5Var.j(26, if3Var.g);
                    yz5Var.k(27, wx3.D(if3Var.h));
                } else {
                    yz5Var.W(20);
                    yz5Var.W(21);
                    yz5Var.W(22);
                    yz5Var.W(23);
                    yz5Var.W(24);
                    yz5Var.W(25);
                    yz5Var.W(26);
                    yz5Var.W(27);
                }
                String str14 = ztfVar.a;
                if (str14 == null) {
                    yz5Var.W(28);
                    return;
                } else {
                    yz5Var.f(28, str14);
                    return;
                }
        }
    }

    @Override // defpackage.v2
    public final String g() {
        switch (this.o) {
            case 0:
                return "DELETE FROM `default_emoji` WHERE `emoji` = ?";
            case 1:
                return "UPDATE OR ABORT `messages` SET `id` = ?,`server_id` = ?,`cid` = ?,`time` = ?,`time_local` = ?,`ttl` = ?,`view_time` = ?,`options` = ?,`live_until` = ?,`delivery_status` = ?,`status` = ?,`delayed_attrs_time_to_fire` = ?,`delayed_attrs_notify_sender` = ? WHERE `id` = ?";
            case 2:
                return "UPDATE OR ABORT `messages` SET `id` = ?,`view_time` = ? WHERE `id` = ?";
            case 3:
                return "UPDATE OR ABORT `phones` SET `id` = ?,`phonebook_id` = ?,`contact_id` = ?,`phone` = ?,`server_phone` = ?,`email` = ?,`first_name` = ?,`last_name` = ?,`avatar_path` = ?,`type` = ? WHERE `id` = ?";
            case 4:
                return "DELETE FROM `recent` WHERE `id` = ?";
            case 5:
                return "UPDATE OR REPLACE `chat_folder` SET `id` = ?,`title` = ?,`emoji` = ?,`order` = ?,`filters` = ?,`isHiddenForAllFolder` = ?,`hideIfEmpty` = ?,`elements` = ?,`creatorId` = ?,`filterSubjects` = ?,`widgets` = ?,`options` = ?,`isRemoved` = ? WHERE `id` = ?";
            case 6:
                return "UPDATE OR REPLACE `webapp_biometry` SET `id` = ?,`user_id` = ?,`bot_id` = ?,`token` = ?,`access_requested` = ?,`access_granted` = ? WHERE `id` = ?";
            default:
                return "UPDATE OR ABORT `WorkSpec` SET `id` = ?,`state` = ?,`worker_class_name` = ?,`input_merger_class_name` = ?,`input` = ?,`output` = ?,`initial_delay` = ?,`interval_duration` = ?,`flex_duration` = ?,`run_attempt_count` = ?,`backoff_policy` = ?,`backoff_delay_duration` = ?,`last_enqueue_time` = ?,`minimum_retention_duration` = ?,`schedule_requested_at` = ?,`run_in_foreground` = ?,`out_of_quota_policy` = ?,`period_count` = ?,`generation` = ?,`required_network_type` = ?,`requires_charging` = ?,`requires_device_idle` = ?,`requires_battery_not_low` = ?,`requires_storage_not_low` = ?,`trigger_content_update_delay` = ?,`trigger_max_content_delay` = ?,`content_uri_triggers` = ? WHERE `id` = ?";
        }
    }
}
