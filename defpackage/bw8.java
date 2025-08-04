package defpackage;

import ru.ok.tamtam.android.db.room.OneMeRoomDatabase;
import ru.ok.tamtam.nano.b;

/* loaded from: classes2.dex */
public final class bw8 extends kz4 {
    public final /* synthetic */ Object X;
    public final /* synthetic */ int o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bw8(Object obj, OneMeRoomDatabase oneMeRoomDatabase, int i) {
        super(oneMeRoomDatabase);
        this.o = i;
        this.X = obj;
    }

    @Override // defpackage.kz4
    public final void A(yz5 yz5Var, Object obj) {
        Object obj2 = this.X;
        switch (this.o) {
            case 0:
                or8 or8Var = (or8) obj;
                yz5Var.j(1, or8Var.a);
                yz5Var.j(2, or8Var.b);
                yz5Var.j(3, or8Var.c);
                yz5Var.j(4, or8Var.d);
                yz5Var.j(5, or8Var.e);
                yz5Var.j(6, or8Var.f);
                yz5Var.j(7, or8Var.g);
                String str = or8Var.h;
                if (str == null) {
                    yz5Var.W(8);
                } else {
                    yz5Var.f(8, str);
                }
                cw8 cw8Var = (cw8) obj2;
                cw8Var.a().getClass();
                yz5Var.k(9, gp8.b(or8Var.i));
                cw8Var.a().getClass();
                byte[] bArrD = p29.d(or8Var.j);
                if (bArrD == null) {
                    yz5Var.W(10);
                } else {
                    yz5Var.k(10, bArrD);
                }
                yz5Var.j(11, or8Var.k);
                yz5Var.j(12, or8Var.l);
                yz5Var.j(13, or8Var.m ? 1L : 0L);
                yz5Var.j(14, or8Var.n);
                String str2 = or8Var.o;
                if (str2 == null) {
                    yz5Var.W(15);
                } else {
                    yz5Var.f(15, str2);
                }
                String str3 = or8Var.p;
                if (str3 == null) {
                    yz5Var.W(16);
                } else {
                    yz5Var.f(16, str3);
                }
                cw8Var.a().getClass();
                yz5Var.j(17, or8Var.q.a);
                cw8Var.a().getClass();
                yz5Var.j(18, us8.e(or8Var.r));
                yz5Var.j(19, or8Var.s);
                yz5Var.j(20, or8Var.t);
                yz5Var.j(21, or8Var.u);
                yz5Var.j(22, or8Var.v);
                yz5Var.j(23, or8Var.w);
                Long l = or8Var.x;
                if (l == null) {
                    yz5Var.W(24);
                } else {
                    yz5Var.j(24, l.longValue());
                }
                Boolean bool = or8Var.y;
                if ((bool == null ? null : Integer.valueOf(bool.booleanValue() ? 1 : 0)) == null) {
                    yz5Var.W(25);
                } else {
                    yz5Var.j(25, r12.intValue());
                }
                yz5Var.j(26, or8Var.a);
                break;
            case 1:
                jp8 jp8Var = (jp8) obj;
                yz5Var.j(1, jp8Var.a);
                yz5Var.j(2, jp8Var.b);
                yz5Var.j(3, jp8Var.c);
                yz5Var.j(4, jp8Var.d);
                yz5Var.j(5, jp8Var.e);
                yz5Var.j(6, jp8Var.f);
                String str4 = jp8Var.g;
                if (str4 == null) {
                    yz5Var.W(7);
                } else {
                    yz5Var.f(7, str4);
                }
                cw8 cw8Var2 = (cw8) obj2;
                cw8Var2.a().getClass();
                yz5Var.j(8, jp8Var.h.a);
                cw8Var2.a().getClass();
                yz5Var.j(9, jp8Var.i.a);
                yz5Var.j(10, jp8Var.j);
                String str5 = jp8Var.k;
                if (str5 == null) {
                    yz5Var.W(11);
                } else {
                    yz5Var.f(11, str5);
                }
                String str6 = jp8Var.l;
                if (str6 == null) {
                    yz5Var.W(12);
                } else {
                    yz5Var.f(12, str6);
                }
                cw8Var2.a().getClass();
                jj7 jj7Var = jp8Var.m;
                byte[] byteArray = jj7Var != null ? gr8.toByteArray(b.f(jj7Var)) : null;
                if (byteArray == null) {
                    yz5Var.W(13);
                } else {
                    yz5Var.k(13, byteArray);
                }
                yz5Var.j(14, jp8Var.n);
                yz5Var.j(15, jp8Var.o ? 1L : 0L);
                yz5Var.j(16, jp8Var.p);
                yz5Var.j(17, jp8Var.q);
                yz5Var.j(18, jp8Var.r ? 1L : 0L);
                yz5Var.j(19, jp8Var.s);
                String str7 = jp8Var.t;
                if (str7 == null) {
                    yz5Var.W(20);
                } else {
                    yz5Var.f(20, str7);
                }
                String str8 = jp8Var.u;
                if (str8 == null) {
                    yz5Var.W(21);
                } else {
                    yz5Var.f(21, str8);
                }
                yz5Var.j(22, jp8Var.v);
                yz5Var.j(23, jp8Var.w);
                cw8Var2.a().getClass();
                yz5Var.j(24, us8.e(jp8Var.J));
                yz5Var.j(25, jp8Var.x);
                yz5Var.j(26, jp8Var.y);
                yz5Var.j(27, jp8Var.z);
                yz5Var.j(28, jp8Var.A);
                yz5Var.j(29, jp8Var.B);
                yz5Var.j(30, jp8Var.C);
                yz5Var.j(31, jp8Var.D);
                yz5Var.j(32, jp8Var.E);
                cw8Var2.a().getClass();
                yz5Var.k(33, gp8.b(jp8Var.F));
                cw8Var2.a().getClass();
                byte[] bArrD2 = p29.d(jp8Var.G);
                if (bArrD2 == null) {
                    yz5Var.W(34);
                } else {
                    yz5Var.k(34, bArrD2);
                }
                Long l2 = jp8Var.H;
                if (l2 == null) {
                    yz5Var.W(35);
                } else {
                    yz5Var.j(35, l2.longValue());
                }
                Boolean bool2 = jp8Var.I;
                if ((bool2 == null ? null : Integer.valueOf(bool2.booleanValue() ? 1 : 0)) == null) {
                    yz5Var.W(36);
                } else {
                    yz5Var.j(36, r12.intValue());
                }
                yz5Var.j(37, jp8Var.a);
                break;
            case 2:
                eve eveVar = (eve) obj;
                yz5Var.j(1, eveVar.a);
                ((cw8) obj2).a().getClass();
                jj7 jj7Var2 = eveVar.b;
                byte[] byteArray2 = jj7Var2 != null ? gr8.toByteArray(b.f(jj7Var2)) : null;
                if (byteArray2 == null) {
                    yz5Var.W(2);
                } else {
                    yz5Var.k(2, byteArray2);
                }
                yz5Var.j(3, eveVar.c);
                yz5Var.j(4, eveVar.a);
                break;
            case 3:
                uve uveVar = (uve) obj;
                yz5Var.j(1, uveVar.a);
                String str9 = uveVar.b;
                if (str9 == null) {
                    yz5Var.W(2);
                } else {
                    yz5Var.f(2, str9);
                }
                cw8 cw8Var3 = (cw8) obj2;
                cw8Var3.a().getClass();
                yz5Var.k(3, gp8.b(uveVar.c));
                cw8Var3.a().getClass();
                yz5Var.j(4, uveVar.d.a);
                yz5Var.j(5, uveVar.a);
                break;
            default:
                aee aeeVar = (aee) obj;
                yz5Var.j(1, aeeVar.a);
                mee meeVar = (mee) obj2;
                meeVar.c.getClass();
                yz5Var.j(2, aeeVar.b.a);
                meeVar.c.getClass();
                yz5Var.j(3, aeeVar.c.a);
                yz5Var.j(4, aeeVar.d);
                yz5Var.j(5, aeeVar.e);
                yz5Var.j(6, aeeVar.f);
                byte[] bArr = aeeVar.g;
                if (bArr == null) {
                    yz5Var.W(7);
                } else {
                    yz5Var.k(7, bArr);
                }
                yz5Var.j(8, aeeVar.h);
                yz5Var.j(9, aeeVar.a);
                break;
        }
    }

    @Override // defpackage.v2
    public final String g() {
        switch (this.o) {
            case 0:
                return "UPDATE OR ABORT `messages` SET `id` = ?,`server_id` = ?,`time` = ?,`chat_id` = ?,`update_time` = ?,`sender` = ?,`cid` = ?,`text` = ?,`elements` = ?,`reactions` = ?,`msg_link_type` = ?,`msg_link_id` = ?,`inserted_from_msg_link` = ?,`msg_link_chat_id` = ?,`msg_link_chat_name` = ?,`msg_link_chat_link` = ?,`status` = ?,`type` = ?,`ttl` = ?,`view_time` = ?,`zoom` = ?,`options` = ?,`live_until` = ?,`delayed_attrs_time_to_fire` = ?,`delayed_attrs_notify_sender` = ? WHERE `id` = ?";
            case 1:
                return "UPDATE OR ABORT `messages` SET `id` = ?,`server_id` = ?,`time` = ?,`update_time` = ?,`sender` = ?,`cid` = ?,`text` = ?,`delivery_status` = ?,`status` = ?,`time_local` = ?,`error` = ?,`localized_error` = ?,`attaches` = ?,`media_type` = ?,`detect_share` = ?,`msg_link_type` = ?,`msg_link_id` = ?,`inserted_from_msg_link` = ?,`msg_link_chat_id` = ?,`msg_link_chat_name` = ?,`msg_link_chat_link` = ?,`msg_link_out_chat_id` = ?,`msg_link_out_msg_id` = ?,`type` = ?,`chat_id` = ?,`ttl` = ?,`channel_views` = ?,`channel_forwards` = ?,`view_time` = ?,`zoom` = ?,`options` = ?,`live_until` = ?,`elements` = ?,`reactions` = ?,`delayed_attrs_time_to_fire` = ?,`delayed_attrs_notify_sender` = ? WHERE `id` = ?";
            case 2:
                return "UPDATE OR ABORT `messages` SET `id` = ?,`attaches` = ?,`media_type` = ? WHERE `id` = ?";
            case 3:
                return "UPDATE OR ABORT `messages` SET `id` = ?,`text` = ?,`elements` = ?,`status` = ? WHERE `id` = ?";
            default:
                return "UPDATE OR REPLACE `tasks` SET `id` = ?,`type` = ?,`status` = ?,`fails_count` = ?,`depends_request_id` = ?,`dependency_type` = ?,`data` = ?,`created_time` = ? WHERE `id` = ?";
        }
    }
}
