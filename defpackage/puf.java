package defpackage;

import androidx.work.impl.model.WorkersQueueDao_Impl;

/* loaded from: classes.dex */
public final class puf extends lz4 {
    public final /* synthetic */ WorkersQueueDao_Impl X;
    public final /* synthetic */ int o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ puf(WorkersQueueDao_Impl workersQueueDao_Impl, aec aecVar, int i) {
        super(aecVar);
        this.o = i;
        this.X = workersQueueDao_Impl;
    }

    @Override // defpackage.lz4
    public final void A(yz5 yz5Var, Object obj) throws Throwable {
        switch (this.o) {
            case 0:
                juf jufVar = (juf) obj;
                String str = jufVar.a;
                if (str == null) {
                    yz5Var.W(1);
                } else {
                    yz5Var.f(1, str);
                }
                String str2 = jufVar.b;
                if (str2 == null) {
                    yz5Var.W(2);
                } else {
                    yz5Var.f(2, str2);
                }
                yz5Var.f(3, this.X.__ExistingWorkPolicy_enumToString(jufVar.c));
                yz5Var.f(4, o23.c0(jufVar.e, ",", null, null, null, 62));
                yz5Var.j(5, jufVar.f);
                yz5Var.j(6, jufVar.g);
                ztf ztfVar = jufVar.d;
                String str3 = ztfVar.a;
                if (str3 == null) {
                    yz5Var.W(7);
                } else {
                    yz5Var.f(7, str3);
                }
                yz5Var.j(8, wx3.G(ztfVar.b));
                String str4 = ztfVar.c;
                if (str4 == null) {
                    yz5Var.W(9);
                } else {
                    yz5Var.f(9, str4);
                }
                String str5 = ztfVar.d;
                if (str5 == null) {
                    yz5Var.W(10);
                } else {
                    yz5Var.f(10, str5);
                }
                byte[] bArrF = zy3.f(ztfVar.e);
                if (bArrF == null) {
                    yz5Var.W(11);
                } else {
                    yz5Var.k(11, bArrF);
                }
                byte[] bArrF2 = zy3.f(ztfVar.f);
                if (bArrF2 == null) {
                    yz5Var.W(12);
                } else {
                    yz5Var.k(12, bArrF2);
                }
                yz5Var.j(13, ztfVar.g);
                yz5Var.j(14, ztfVar.h);
                yz5Var.j(15, ztfVar.i);
                yz5Var.j(16, ztfVar.k);
                yz5Var.j(17, wx3.a(ztfVar.l));
                yz5Var.j(18, ztfVar.m);
                yz5Var.j(19, ztfVar.n);
                yz5Var.j(20, ztfVar.o);
                yz5Var.j(21, ztfVar.p);
                yz5Var.j(22, ztfVar.q ? 1L : 0L);
                yz5Var.j(23, wx3.A(ztfVar.r));
                yz5Var.j(24, ztfVar.s);
                yz5Var.j(25, ztfVar.t);
                if3 if3Var = ztfVar.j;
                yz5Var.j(26, wx3.x(if3Var.a));
                yz5Var.j(27, if3Var.b ? 1L : 0L);
                yz5Var.j(28, if3Var.c ? 1L : 0L);
                yz5Var.j(29, if3Var.d ? 1L : 0L);
                yz5Var.j(30, if3Var.e ? 1L : 0L);
                yz5Var.j(31, if3Var.f);
                yz5Var.j(32, if3Var.g);
                yz5Var.k(33, wx3.D(if3Var.h));
                break;
            default:
                juf jufVar2 = (juf) obj;
                String str6 = jufVar2.a;
                if (str6 == null) {
                    yz5Var.W(1);
                } else {
                    yz5Var.f(1, str6);
                }
                String str7 = jufVar2.b;
                if (str7 == null) {
                    yz5Var.W(2);
                } else {
                    yz5Var.f(2, str7);
                }
                yz5Var.f(3, this.X.__ExistingWorkPolicy_enumToString(jufVar2.c));
                yz5Var.f(4, o23.c0(jufVar2.e, ",", null, null, null, 62));
                yz5Var.j(5, jufVar2.f);
                yz5Var.j(6, jufVar2.g);
                ztf ztfVar2 = jufVar2.d;
                String str8 = ztfVar2.a;
                if (str8 == null) {
                    yz5Var.W(7);
                } else {
                    yz5Var.f(7, str8);
                }
                yz5Var.j(8, wx3.G(ztfVar2.b));
                String str9 = ztfVar2.c;
                if (str9 == null) {
                    yz5Var.W(9);
                } else {
                    yz5Var.f(9, str9);
                }
                String str10 = ztfVar2.d;
                if (str10 == null) {
                    yz5Var.W(10);
                } else {
                    yz5Var.f(10, str10);
                }
                byte[] bArrF3 = zy3.f(ztfVar2.e);
                if (bArrF3 == null) {
                    yz5Var.W(11);
                } else {
                    yz5Var.k(11, bArrF3);
                }
                byte[] bArrF4 = zy3.f(ztfVar2.f);
                if (bArrF4 == null) {
                    yz5Var.W(12);
                } else {
                    yz5Var.k(12, bArrF4);
                }
                yz5Var.j(13, ztfVar2.g);
                yz5Var.j(14, ztfVar2.h);
                yz5Var.j(15, ztfVar2.i);
                yz5Var.j(16, ztfVar2.k);
                yz5Var.j(17, wx3.a(ztfVar2.l));
                yz5Var.j(18, ztfVar2.m);
                yz5Var.j(19, ztfVar2.n);
                yz5Var.j(20, ztfVar2.o);
                yz5Var.j(21, ztfVar2.p);
                yz5Var.j(22, ztfVar2.q ? 1L : 0L);
                yz5Var.j(23, wx3.A(ztfVar2.r));
                yz5Var.j(24, ztfVar2.s);
                yz5Var.j(25, ztfVar2.t);
                if3 if3Var2 = ztfVar2.j;
                yz5Var.j(26, wx3.x(if3Var2.a));
                yz5Var.j(27, if3Var2.b ? 1L : 0L);
                yz5Var.j(28, if3Var2.c ? 1L : 0L);
                yz5Var.j(29, if3Var2.d ? 1L : 0L);
                yz5Var.j(30, if3Var2.e ? 1L : 0L);
                yz5Var.j(31, if3Var2.f);
                yz5Var.j(32, if3Var2.g);
                yz5Var.k(33, wx3.D(if3Var2.h));
                break;
        }
    }

    @Override // defpackage.v2
    public final String g() {
        switch (this.o) {
            case 0:
                return "INSERT OR IGNORE INTO `WorkerQueueItem` (`uuid`,`uniqueWorkName`,`existingWorkPolicy`,`tags`,`time`,`state`,`work_spec_id`,`work_spec_state`,`work_spec_worker_class_name`,`work_spec_input_merger_class_name`,`work_spec_input`,`work_spec_output`,`work_spec_initial_delay`,`work_spec_interval_duration`,`work_spec_flex_duration`,`work_spec_run_attempt_count`,`work_spec_backoff_policy`,`work_spec_backoff_delay_duration`,`work_spec_last_enqueue_time`,`work_spec_minimum_retention_duration`,`work_spec_schedule_requested_at`,`work_spec_run_in_foreground`,`work_spec_out_of_quota_policy`,`work_spec_period_count`,`work_spec_generation`,`work_spec_required_network_type`,`work_spec_requires_charging`,`work_spec_requires_device_idle`,`work_spec_requires_battery_not_low`,`work_spec_requires_storage_not_low`,`work_spec_trigger_content_update_delay`,`work_spec_trigger_max_content_delay`,`work_spec_content_uri_triggers`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            default:
                return "INSERT OR REPLACE INTO `WorkerQueueItem` (`uuid`,`uniqueWorkName`,`existingWorkPolicy`,`tags`,`time`,`state`,`work_spec_id`,`work_spec_state`,`work_spec_worker_class_name`,`work_spec_input_merger_class_name`,`work_spec_input`,`work_spec_output`,`work_spec_initial_delay`,`work_spec_interval_duration`,`work_spec_flex_duration`,`work_spec_run_attempt_count`,`work_spec_backoff_policy`,`work_spec_backoff_delay_duration`,`work_spec_last_enqueue_time`,`work_spec_minimum_retention_duration`,`work_spec_schedule_requested_at`,`work_spec_run_in_foreground`,`work_spec_out_of_quota_policy`,`work_spec_period_count`,`work_spec_generation`,`work_spec_required_network_type`,`work_spec_requires_charging`,`work_spec_requires_device_idle`,`work_spec_requires_battery_not_low`,`work_spec_requires_storage_not_low`,`work_spec_trigger_content_update_delay`,`work_spec_trigger_max_content_delay`,`work_spec_content_uri_triggers`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }
    }
}
