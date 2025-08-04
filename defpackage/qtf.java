package defpackage;

/* loaded from: classes.dex */
public final class qtf extends lz4 {
    public final /* synthetic */ int o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qtf(aec aecVar, int i) {
        super(aecVar);
        this.o = i;
    }

    @Override // defpackage.lz4
    public final void A(yz5 yz5Var, Object obj) throws Throwable {
        switch (this.o) {
            case 0:
                ptf ptfVar = (ptf) obj;
                String str = ptfVar.a;
                if (str == null) {
                    yz5Var.W(1);
                } else {
                    yz5Var.f(1, str);
                }
                byte[] bArrF = zy3.f(ptfVar.b);
                if (bArrF != null) {
                    yz5Var.k(2, bArrF);
                    break;
                } else {
                    yz5Var.W(2);
                    break;
                }
            case 1:
                ztf ztfVar = (ztf) obj;
                String str2 = ztfVar.a;
                if (str2 == null) {
                    yz5Var.W(1);
                } else {
                    yz5Var.f(1, str2);
                }
                yz5Var.j(2, wx3.G(ztfVar.b));
                String str3 = ztfVar.c;
                if (str3 == null) {
                    yz5Var.W(3);
                } else {
                    yz5Var.f(3, str3);
                }
                String str4 = ztfVar.d;
                if (str4 == null) {
                    yz5Var.W(4);
                } else {
                    yz5Var.f(4, str4);
                }
                byte[] bArrF2 = zy3.f(ztfVar.e);
                if (bArrF2 == null) {
                    yz5Var.W(5);
                } else {
                    yz5Var.k(5, bArrF2);
                }
                byte[] bArrF3 = zy3.f(ztfVar.f);
                if (bArrF3 == null) {
                    yz5Var.W(6);
                } else {
                    yz5Var.k(6, bArrF3);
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
                if (if3Var == null) {
                    yz5Var.W(20);
                    yz5Var.W(21);
                    yz5Var.W(22);
                    yz5Var.W(23);
                    yz5Var.W(24);
                    yz5Var.W(25);
                    yz5Var.W(26);
                    yz5Var.W(27);
                    break;
                } else {
                    yz5Var.j(20, wx3.x(if3Var.a));
                    yz5Var.j(21, if3Var.b ? 1L : 0L);
                    yz5Var.j(22, if3Var.c ? 1L : 0L);
                    yz5Var.j(23, if3Var.d ? 1L : 0L);
                    yz5Var.j(24, if3Var.e ? 1L : 0L);
                    yz5Var.j(25, if3Var.f);
                    yz5Var.j(26, if3Var.g);
                    yz5Var.k(27, wx3.D(if3Var.h));
                    break;
                }
            default:
                cuf cufVar = (cuf) obj;
                String str5 = cufVar.a;
                if (str5 == null) {
                    yz5Var.W(1);
                } else {
                    yz5Var.f(1, str5);
                }
                String str6 = cufVar.b;
                if (str6 != null) {
                    yz5Var.f(2, str6);
                    break;
                } else {
                    yz5Var.W(2);
                    break;
                }
        }
    }

    @Override // defpackage.v2
    public final String g() {
        switch (this.o) {
            case 0:
                return "INSERT OR REPLACE INTO `WorkProgress` (`work_spec_id`,`progress`) VALUES (?,?)";
            case 1:
                return "INSERT OR IGNORE INTO `WorkSpec` (`id`,`state`,`worker_class_name`,`input_merger_class_name`,`input`,`output`,`initial_delay`,`interval_duration`,`flex_duration`,`run_attempt_count`,`backoff_policy`,`backoff_delay_duration`,`last_enqueue_time`,`minimum_retention_duration`,`schedule_requested_at`,`run_in_foreground`,`out_of_quota_policy`,`period_count`,`generation`,`required_network_type`,`requires_charging`,`requires_device_idle`,`requires_battery_not_low`,`requires_storage_not_low`,`trigger_content_update_delay`,`trigger_max_content_delay`,`content_uri_triggers`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            default:
                return "INSERT OR IGNORE INTO `WorkTag` (`tag`,`work_spec_id`) VALUES (?,?)";
        }
    }
}
