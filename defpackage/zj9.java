package defpackage;

import java.util.Calendar;
import java.util.Date;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public final class zj9 implements bk9 {
    public final long b;
    public final long c;

    public zj9(long j, long j2) {
        this.b = j;
        this.c = j2;
    }

    public final Date a(Date date) {
        int year = date.getYear();
        int month = date.getMonth();
        int date2 = date.getDate();
        int i = zp4.o;
        eq4 eq4Var = eq4.HOURS;
        long j = this.c;
        return new Date(year, month, date2, (int) zp4.i(j, eq4Var), (int) (zp4.i(j, eq4.MINUTES) % 60));
    }

    public final boolean b() {
        Date time = Calendar.getInstance().getTime();
        Date dateC = c(time);
        Date dateA = a(time);
        if ((time.compareTo(dateC) < 0 || time.compareTo(dateA) > 0) && dateC.compareTo(dateA) > 0) {
            dateC.setTime(dateC.getTime() - TimeUnit.DAYS.toMillis(1L));
        } else if (dateA.compareTo(dateC) < 0) {
            dateA.setTime(TimeUnit.DAYS.toMillis(1L) + dateA.getTime());
        }
        return time.compareTo(dateC) >= 0 && time.compareTo(dateA) < 0;
    }

    public final Date c(Date date) {
        int year = date.getYear();
        int month = date.getMonth();
        int date2 = date.getDate();
        int i = zp4.o;
        eq4 eq4Var = eq4.HOURS;
        long j = this.b;
        return new Date(year, month, date2, (int) zp4.i(j, eq4Var), (int) (zp4.i(j, eq4.MINUTES) % 60));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zj9)) {
            return false;
        }
        zj9 zj9Var = (zj9) obj;
        return zp4.d(this.b, zj9Var.b) && zp4.d(this.c, zj9Var.c);
    }

    public final int hashCode() {
        int i = zp4.o;
        return Long.hashCode(this.c) + (Long.hashCode(this.b) * 31);
    }

    public final String toString() {
        return c3d.i("Schedule(startTime=", zp4.j(this.b), ", endTime=", zp4.j(this.c), ")");
    }
}
