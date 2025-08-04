package defpackage;

import android.database.Cursor;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import one.me.common.drawable.SavedMessagesIconDrawable;
import org.apache.http.util.LangUtils;
import org.webrtc.PeerConnectionFactory;
import ru.ok.tamtam.android.db.room.OneMeRoomDatabase;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes2.dex */
public final /* synthetic */ class d52 implements of3, v1b, kh7, lh7, j26, le8 {
    public final /* synthetic */ int a;
    public final /* synthetic */ List b;

    public /* synthetic */ d52(int i, List list) {
        this.a = i;
        this.b = list;
    }

    @Override // defpackage.of3
    public void accept(Object obj) {
        List list = this.b;
        switch (this.a) {
            case 0:
                y52 y52Var = (y52) obj;
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    y52Var.d().put((Long) it.next(), 0L);
                }
                break;
            case 1:
                y52 y52Var2 = (y52) obj;
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    y52Var2.d().remove((Long) it2.next());
                }
                break;
            case 2:
                y52 y52Var3 = (y52) obj;
                y52Var3.getClass();
                Iterator it3 = list.iterator();
                while (it3.hasNext()) {
                    y52Var3.R.remove((Long) it3.next());
                }
                break;
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                udd.s("fa5", String.format(Locale.ENGLISH, "onAssetsUpdate: failed to store stickers %s", list), (Throwable) obj);
                break;
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                udd.s("fa5", String.format(Locale.ENGLISH, "removeFromFavorites: failed: ids=%s", list), (Throwable) obj);
                break;
            case 19:
                ((p10) obj).a = list;
                break;
            case 26:
                udd.u("lud", (Throwable) obj, "storeStickerSets: failed for sets = %s", list);
                break;
            default:
                udd.p("jee", "hasTasksByTypesInDb: tasks count=%d, for types=%s", (Long) obj, list);
                break;
        }
    }

    @Override // defpackage.j26
    /* renamed from: apply */
    public Object mo45apply(Object obj) {
        switch (this.a) {
            case 6:
                final ha5 ha5Var = (ha5) obj;
                final List list = this.b;
                final int i = 0;
                return new y63(1, new j6() { // from class: x85
                    @Override // defpackage.j6
                    public final void run() {
                        switch (i) {
                            case 0:
                                ha5Var.a(list);
                                return;
                            default:
                                List list2 = list;
                                ha5 ha5Var2 = ha5Var;
                                aec aecVar = ha5Var2.a;
                                aecVar.c();
                                try {
                                    ha5Var2.getClass();
                                    pec pecVarA = pec.a(0, "SELECT MAX(`index`) FROM favorite_stickers");
                                    aec aecVar2 = ha5Var2.a;
                                    aecVar2.b();
                                    Cursor cursorO = aecVar2.o(pecVarA, null);
                                    try {
                                        int i2 = cursorO.moveToFirst() ? cursorO.getInt(0) : 0;
                                        cursorO.close();
                                        pecVarA.m();
                                        ha5.b(i2 + 1, list2);
                                        aecVar.r();
                                        return;
                                    } catch (Throwable th) {
                                        cursorO.close();
                                        pecVarA.m();
                                        throw th;
                                    }
                                } finally {
                                    aecVar.l();
                                }
                        }
                    }
                });
            case 7:
                final ha5 ha5Var2 = (ha5) obj;
                final List list2 = this.b;
                final int i2 = 1;
                return new y63(1, new j6() { // from class: x85
                    @Override // defpackage.j6
                    public final void run() {
                        switch (i2) {
                            case 0:
                                ha5Var2.a(list2);
                                return;
                            default:
                                List list22 = list2;
                                ha5 ha5Var22 = ha5Var2;
                                aec aecVar = ha5Var22.a;
                                aecVar.c();
                                try {
                                    ha5Var22.getClass();
                                    pec pecVarA = pec.a(0, "SELECT MAX(`index`) FROM favorite_stickers");
                                    aec aecVar2 = ha5Var22.a;
                                    aecVar2.b();
                                    Cursor cursorO = aecVar2.o(pecVarA, null);
                                    try {
                                        int i22 = cursorO.moveToFirst() ? cursorO.getInt(0) : 0;
                                        cursorO.close();
                                        pecVarA.m();
                                        ha5.b(i22 + 1, list22);
                                        aecVar.r();
                                        return;
                                    } catch (Throwable th) {
                                        cursorO.close();
                                        pecVarA.m();
                                        throw th;
                                    }
                                } finally {
                                    aecVar.l();
                                }
                        }
                    }
                });
            case 8:
                ha5 ha5Var3 = (ha5) obj;
                ha5Var3.getClass();
                return new y63(2, new ga5(ha5Var3, this.b, 1));
            case 9:
                return new w63(((p95) obj).a(), 2, new d52(12, this.b));
            case 10:
                return new w63(((p95) obj).a(), 2, new d52(14, this.b));
            case 11:
                return new w63(((p95) obj).a(), 2, new d52(12, this.b));
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                final y95 y95Var = (y95) obj;
                final List list3 = this.b;
                final int i3 = 0;
                return new y63(1, new j6() { // from class: o95
                    @Override // defpackage.j6
                    public final void run() {
                        switch (i3) {
                            case 0:
                                y95Var.a(list3);
                                return;
                            default:
                                List list4 = list3;
                                y95 y95Var2 = y95Var;
                                aec aecVar = y95Var2.a;
                                aecVar.c();
                                try {
                                    y95Var2.getClass();
                                    pec pecVarA = pec.a(0, "SELECT MAX(`index`) FROM favorite_sticker_sets");
                                    aec aecVar2 = y95Var2.a;
                                    aecVar2.b();
                                    Cursor cursorO = aecVar2.o(pecVarA, null);
                                    try {
                                        int i4 = cursorO.moveToFirst() ? cursorO.getInt(0) : 0;
                                        cursorO.close();
                                        pecVarA.m();
                                        y95.b(i4 + 1, list4);
                                        aecVar.r();
                                        return;
                                    } catch (Throwable th) {
                                        cursorO.close();
                                        pecVarA.m();
                                        throw th;
                                    }
                                } finally {
                                    aecVar.l();
                                }
                        }
                    }
                });
            case 13:
                final y95 y95Var2 = (y95) obj;
                final List list4 = this.b;
                final int i4 = 1;
                return new y63(1, new j6() { // from class: o95
                    @Override // defpackage.j6
                    public final void run() {
                        switch (i4) {
                            case 0:
                                y95Var2.a(list4);
                                return;
                            default:
                                List list42 = list4;
                                y95 y95Var22 = y95Var2;
                                aec aecVar = y95Var22.a;
                                aecVar.c();
                                try {
                                    y95Var22.getClass();
                                    pec pecVarA = pec.a(0, "SELECT MAX(`index`) FROM favorite_sticker_sets");
                                    aec aecVar2 = y95Var22.a;
                                    aecVar2.b();
                                    Cursor cursorO = aecVar2.o(pecVarA, null);
                                    try {
                                        int i42 = cursorO.moveToFirst() ? cursorO.getInt(0) : 0;
                                        cursorO.close();
                                        pecVarA.m();
                                        y95.b(i42 + 1, list42);
                                        aecVar.r();
                                        return;
                                    } catch (Throwable th) {
                                        cursorO.close();
                                        pecVarA.m();
                                        throw th;
                                    }
                                } finally {
                                    aecVar.l();
                                }
                        }
                    }
                });
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                y95 y95Var3 = (y95) obj;
                y95Var3.getClass();
                return new y63(2, new x95(y95Var3, this.b, 1));
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
            case LangUtils.HASH_SEED /* 17 */:
            case 18:
            case 19:
            case 20:
            default:
                mud mudVar = (mud) obj;
                mudVar.getClass();
                return new y63(2, new uh(mudVar, 24, this.b));
            case 21:
                b2c b2cVar = (b2c) obj;
                b2cVar.getClass();
                StringBuilder sb = new StringBuilder();
                sb.append("SELECT * FROM recent WHERE recent_type IN (");
                List list5 = this.b;
                int size = list5.size();
                a06.e(sb, size);
                sb.append(") ORDER BY `recent_time` DESC");
                pec pecVarA = pec.a(size, sb.toString());
                Iterator it = list5.iterator();
                int i5 = 1;
                while (it.hasNext()) {
                    pecVarA.j(i5, ((r2c) it.next()).a);
                    i5++;
                }
                return js.g((OneMeRoomDatabase) b2cVar.a, new String[]{"recent"}, new z1c(b2cVar, pecVarA, 4));
            case 22:
                return new ps9(new au9(ms9.j((List) obj), new lpa(12), 3), new d52(20, this.b), 1).v().n();
        }
    }

    @Override // defpackage.le8
    public Object h(cd8 cd8Var, ic8 ic8Var, int i) {
        switch (this.a) {
        }
        return cd8Var.k(ic8Var, (e8c) this.b);
    }

    @Override // defpackage.kh7
    public void invoke(Object obj) {
        switch (this.a) {
            case 4:
                ((gya) obj).k(this.b);
                break;
            default:
                ((hya) obj).k(this.b);
                break;
        }
    }

    @Override // defpackage.v1b
    public boolean test(Object obj) {
        switch (this.a) {
            case 3:
                return !ek8.f(this.b, new f00(((ym8) obj).a, 10));
            case 20:
                return this.b.contains(((f2c) obj).a);
            case 23:
                final Long l = (Long) obj;
                final int i = 0;
                return !((Boolean) new rs9(ms9.j(this.b), new v1b() { // from class: ysd
                    @Override // defpackage.v1b
                    public final boolean test(Object obj2) {
                        switch (i) {
                            case 0:
                                if (((osd) obj2).a == l.longValue()) {
                                }
                                break;
                            default:
                                if (((bud) obj2).a == l.longValue()) {
                                }
                                break;
                        }
                        return false;
                    }
                }).e()).booleanValue();
            case SavedMessagesIconDrawable.NORMAL_ICON_SIZE /* 24 */:
                Map.Entry entry = (Map.Entry) obj;
                return this.b.contains(entry.getKey()) && entry.getValue() != null;
            default:
                final Long l2 = (Long) obj;
                final int i2 = 1;
                return !((Boolean) new rs9(ms9.j(this.b), new v1b() { // from class: ysd
                    @Override // defpackage.v1b
                    public final boolean test(Object obj2) {
                        switch (i2) {
                            case 0:
                                if (((osd) obj2).a == l2.longValue()) {
                                }
                                break;
                            default:
                                if (((bud) obj2).a == l2.longValue()) {
                                }
                                break;
                        }
                        return false;
                    }
                }).e()).booleanValue();
        }
    }
}
