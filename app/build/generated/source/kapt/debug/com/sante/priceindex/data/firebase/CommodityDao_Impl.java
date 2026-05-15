package com.sante.priceindex.data.firebase;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.sante.priceindex.data.model.Commodity;
import com.sante.priceindex.data.model.PriceHistory;
import com.sante.priceindex.data.model.PriceTrend;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import javax.annotation.processing.Generated;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class CommodityDao_Impl implements CommodityDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<Commodity> __insertionAdapterOfCommodity;

  private final Converters __converters = new Converters();

  private final EntityInsertionAdapter<PriceHistory> __insertionAdapterOfPriceHistory;

  private final EntityDeletionOrUpdateAdapter<Commodity> __updateAdapterOfCommodity;

  private final SharedSQLiteStatement __preparedStmtOfSetFavourite;

  private final SharedSQLiteStatement __preparedStmtOfDeleteOldHistory;

  public CommodityDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfCommodity = new EntityInsertionAdapter<Commodity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `commodities` (`id`,`name`,`mandiPricePerKg`,`unit`,`trend`,`previousPrice`,`isFavourite`,`lastUpdated`) VALUES (?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final Commodity entity) {
        if (entity.getId() == null) {
          statement.bindNull(1);
        } else {
          statement.bindString(1, entity.getId());
        }
        if (entity.getName() == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.getName());
        }
        statement.bindDouble(3, entity.getMandiPricePerKg());
        if (entity.getUnit() == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.getUnit());
        }
        final String _tmp = __converters.fromPriceTrend(entity.getTrend());
        if (_tmp == null) {
          statement.bindNull(5);
        } else {
          statement.bindString(5, _tmp);
        }
        statement.bindDouble(6, entity.getPreviousPrice());
        final int _tmp_1 = entity.isFavourite() ? 1 : 0;
        statement.bindLong(7, _tmp_1);
        statement.bindLong(8, entity.getLastUpdated());
      }
    };
    this.__insertionAdapterOfPriceHistory = new EntityInsertionAdapter<PriceHistory>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `price_history` (`historyId`,`commodityId`,`price`,`date`) VALUES (nullif(?, 0),?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final PriceHistory entity) {
        statement.bindLong(1, entity.getHistoryId());
        if (entity.getCommodityId() == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.getCommodityId());
        }
        statement.bindDouble(3, entity.getPrice());
        statement.bindLong(4, entity.getDate());
      }
    };
    this.__updateAdapterOfCommodity = new EntityDeletionOrUpdateAdapter<Commodity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `commodities` SET `id` = ?,`name` = ?,`mandiPricePerKg` = ?,`unit` = ?,`trend` = ?,`previousPrice` = ?,`isFavourite` = ?,`lastUpdated` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final Commodity entity) {
        if (entity.getId() == null) {
          statement.bindNull(1);
        } else {
          statement.bindString(1, entity.getId());
        }
        if (entity.getName() == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.getName());
        }
        statement.bindDouble(3, entity.getMandiPricePerKg());
        if (entity.getUnit() == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.getUnit());
        }
        final String _tmp = __converters.fromPriceTrend(entity.getTrend());
        if (_tmp == null) {
          statement.bindNull(5);
        } else {
          statement.bindString(5, _tmp);
        }
        statement.bindDouble(6, entity.getPreviousPrice());
        final int _tmp_1 = entity.isFavourite() ? 1 : 0;
        statement.bindLong(7, _tmp_1);
        statement.bindLong(8, entity.getLastUpdated());
        if (entity.getId() == null) {
          statement.bindNull(9);
        } else {
          statement.bindString(9, entity.getId());
        }
      }
    };
    this.__preparedStmtOfSetFavourite = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE commodities SET isFavourite = ? WHERE id = ?";
        return _query;
      }
    };
    this.__preparedStmtOfDeleteOldHistory = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM price_history WHERE date < ?";
        return _query;
      }
    };
  }

  @Override
  public Object insertAll(final List<Commodity> commodities,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfCommodity.insert(commodities);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object insertHistory(final List<PriceHistory> history,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfPriceHistory.insert(history);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object updateCommodity(final Commodity commodity,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __updateAdapterOfCommodity.handle(commodity);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object setFavourite(final String id, final boolean isFav,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfSetFavourite.acquire();
        int _argIndex = 1;
        final int _tmp = isFav ? 1 : 0;
        _stmt.bindLong(_argIndex, _tmp);
        _argIndex = 2;
        if (id == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindString(_argIndex, id);
        }
        try {
          __db.beginTransaction();
          try {
            _stmt.executeUpdateDelete();
            __db.setTransactionSuccessful();
            return Unit.INSTANCE;
          } finally {
            __db.endTransaction();
          }
        } finally {
          __preparedStmtOfSetFavourite.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object deleteOldHistory(final long cutoff, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteOldHistory.acquire();
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, cutoff);
        try {
          __db.beginTransaction();
          try {
            _stmt.executeUpdateDelete();
            __db.setTransactionSuccessful();
            return Unit.INSTANCE;
          } finally {
            __db.endTransaction();
          }
        } finally {
          __preparedStmtOfDeleteOldHistory.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public LiveData<List<Commodity>> getAllCommodities() {
    final String _sql = "SELECT * FROM commodities ORDER BY isFavourite DESC, name ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return __db.getInvalidationTracker().createLiveData(new String[] {"commodities"}, false, new Callable<List<Commodity>>() {
      @Override
      @Nullable
      public List<Commodity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
          final int _cursorIndexOfMandiPricePerKg = CursorUtil.getColumnIndexOrThrow(_cursor, "mandiPricePerKg");
          final int _cursorIndexOfUnit = CursorUtil.getColumnIndexOrThrow(_cursor, "unit");
          final int _cursorIndexOfTrend = CursorUtil.getColumnIndexOrThrow(_cursor, "trend");
          final int _cursorIndexOfPreviousPrice = CursorUtil.getColumnIndexOrThrow(_cursor, "previousPrice");
          final int _cursorIndexOfIsFavourite = CursorUtil.getColumnIndexOrThrow(_cursor, "isFavourite");
          final int _cursorIndexOfLastUpdated = CursorUtil.getColumnIndexOrThrow(_cursor, "lastUpdated");
          final List<Commodity> _result = new ArrayList<Commodity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Commodity _item;
            final String _tmpId;
            if (_cursor.isNull(_cursorIndexOfId)) {
              _tmpId = null;
            } else {
              _tmpId = _cursor.getString(_cursorIndexOfId);
            }
            final String _tmpName;
            if (_cursor.isNull(_cursorIndexOfName)) {
              _tmpName = null;
            } else {
              _tmpName = _cursor.getString(_cursorIndexOfName);
            }
            final double _tmpMandiPricePerKg;
            _tmpMandiPricePerKg = _cursor.getDouble(_cursorIndexOfMandiPricePerKg);
            final String _tmpUnit;
            if (_cursor.isNull(_cursorIndexOfUnit)) {
              _tmpUnit = null;
            } else {
              _tmpUnit = _cursor.getString(_cursorIndexOfUnit);
            }
            final PriceTrend _tmpTrend;
            final String _tmp;
            if (_cursor.isNull(_cursorIndexOfTrend)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getString(_cursorIndexOfTrend);
            }
            _tmpTrend = __converters.toPriceTrend(_tmp);
            final double _tmpPreviousPrice;
            _tmpPreviousPrice = _cursor.getDouble(_cursorIndexOfPreviousPrice);
            final boolean _tmpIsFavourite;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfIsFavourite);
            _tmpIsFavourite = _tmp_1 != 0;
            final long _tmpLastUpdated;
            _tmpLastUpdated = _cursor.getLong(_cursorIndexOfLastUpdated);
            _item = new Commodity(_tmpId,_tmpName,_tmpMandiPricePerKg,_tmpUnit,_tmpTrend,_tmpPreviousPrice,_tmpIsFavourite,_tmpLastUpdated);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public LiveData<List<Commodity>> getFavouriteCommodities() {
    final String _sql = "SELECT * FROM commodities WHERE isFavourite = 1 ORDER BY name ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return __db.getInvalidationTracker().createLiveData(new String[] {"commodities"}, false, new Callable<List<Commodity>>() {
      @Override
      @Nullable
      public List<Commodity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
          final int _cursorIndexOfMandiPricePerKg = CursorUtil.getColumnIndexOrThrow(_cursor, "mandiPricePerKg");
          final int _cursorIndexOfUnit = CursorUtil.getColumnIndexOrThrow(_cursor, "unit");
          final int _cursorIndexOfTrend = CursorUtil.getColumnIndexOrThrow(_cursor, "trend");
          final int _cursorIndexOfPreviousPrice = CursorUtil.getColumnIndexOrThrow(_cursor, "previousPrice");
          final int _cursorIndexOfIsFavourite = CursorUtil.getColumnIndexOrThrow(_cursor, "isFavourite");
          final int _cursorIndexOfLastUpdated = CursorUtil.getColumnIndexOrThrow(_cursor, "lastUpdated");
          final List<Commodity> _result = new ArrayList<Commodity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Commodity _item;
            final String _tmpId;
            if (_cursor.isNull(_cursorIndexOfId)) {
              _tmpId = null;
            } else {
              _tmpId = _cursor.getString(_cursorIndexOfId);
            }
            final String _tmpName;
            if (_cursor.isNull(_cursorIndexOfName)) {
              _tmpName = null;
            } else {
              _tmpName = _cursor.getString(_cursorIndexOfName);
            }
            final double _tmpMandiPricePerKg;
            _tmpMandiPricePerKg = _cursor.getDouble(_cursorIndexOfMandiPricePerKg);
            final String _tmpUnit;
            if (_cursor.isNull(_cursorIndexOfUnit)) {
              _tmpUnit = null;
            } else {
              _tmpUnit = _cursor.getString(_cursorIndexOfUnit);
            }
            final PriceTrend _tmpTrend;
            final String _tmp;
            if (_cursor.isNull(_cursorIndexOfTrend)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getString(_cursorIndexOfTrend);
            }
            _tmpTrend = __converters.toPriceTrend(_tmp);
            final double _tmpPreviousPrice;
            _tmpPreviousPrice = _cursor.getDouble(_cursorIndexOfPreviousPrice);
            final boolean _tmpIsFavourite;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfIsFavourite);
            _tmpIsFavourite = _tmp_1 != 0;
            final long _tmpLastUpdated;
            _tmpLastUpdated = _cursor.getLong(_cursorIndexOfLastUpdated);
            _item = new Commodity(_tmpId,_tmpName,_tmpMandiPricePerKg,_tmpUnit,_tmpTrend,_tmpPreviousPrice,_tmpIsFavourite,_tmpLastUpdated);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Object getCommodityById(final String id,
      final Continuation<? super Commodity> $completion) {
    final String _sql = "SELECT * FROM commodities WHERE id = ? LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (id == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, id);
    }
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<Commodity>() {
      @Override
      @Nullable
      public Commodity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
          final int _cursorIndexOfMandiPricePerKg = CursorUtil.getColumnIndexOrThrow(_cursor, "mandiPricePerKg");
          final int _cursorIndexOfUnit = CursorUtil.getColumnIndexOrThrow(_cursor, "unit");
          final int _cursorIndexOfTrend = CursorUtil.getColumnIndexOrThrow(_cursor, "trend");
          final int _cursorIndexOfPreviousPrice = CursorUtil.getColumnIndexOrThrow(_cursor, "previousPrice");
          final int _cursorIndexOfIsFavourite = CursorUtil.getColumnIndexOrThrow(_cursor, "isFavourite");
          final int _cursorIndexOfLastUpdated = CursorUtil.getColumnIndexOrThrow(_cursor, "lastUpdated");
          final Commodity _result;
          if (_cursor.moveToFirst()) {
            final String _tmpId;
            if (_cursor.isNull(_cursorIndexOfId)) {
              _tmpId = null;
            } else {
              _tmpId = _cursor.getString(_cursorIndexOfId);
            }
            final String _tmpName;
            if (_cursor.isNull(_cursorIndexOfName)) {
              _tmpName = null;
            } else {
              _tmpName = _cursor.getString(_cursorIndexOfName);
            }
            final double _tmpMandiPricePerKg;
            _tmpMandiPricePerKg = _cursor.getDouble(_cursorIndexOfMandiPricePerKg);
            final String _tmpUnit;
            if (_cursor.isNull(_cursorIndexOfUnit)) {
              _tmpUnit = null;
            } else {
              _tmpUnit = _cursor.getString(_cursorIndexOfUnit);
            }
            final PriceTrend _tmpTrend;
            final String _tmp;
            if (_cursor.isNull(_cursorIndexOfTrend)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getString(_cursorIndexOfTrend);
            }
            _tmpTrend = __converters.toPriceTrend(_tmp);
            final double _tmpPreviousPrice;
            _tmpPreviousPrice = _cursor.getDouble(_cursorIndexOfPreviousPrice);
            final boolean _tmpIsFavourite;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfIsFavourite);
            _tmpIsFavourite = _tmp_1 != 0;
            final long _tmpLastUpdated;
            _tmpLastUpdated = _cursor.getLong(_cursorIndexOfLastUpdated);
            _result = new Commodity(_tmpId,_tmpName,_tmpMandiPricePerKg,_tmpUnit,_tmpTrend,_tmpPreviousPrice,_tmpIsFavourite,_tmpLastUpdated);
          } else {
            _result = null;
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, $completion);
  }

  @Override
  public LiveData<List<PriceHistory>> getHistoryForCommodity(final String id) {
    final String _sql = "SELECT * FROM price_history WHERE commodityId = ? ORDER BY date DESC LIMIT 7";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (id == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, id);
    }
    return __db.getInvalidationTracker().createLiveData(new String[] {"price_history"}, false, new Callable<List<PriceHistory>>() {
      @Override
      @Nullable
      public List<PriceHistory> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfHistoryId = CursorUtil.getColumnIndexOrThrow(_cursor, "historyId");
          final int _cursorIndexOfCommodityId = CursorUtil.getColumnIndexOrThrow(_cursor, "commodityId");
          final int _cursorIndexOfPrice = CursorUtil.getColumnIndexOrThrow(_cursor, "price");
          final int _cursorIndexOfDate = CursorUtil.getColumnIndexOrThrow(_cursor, "date");
          final List<PriceHistory> _result = new ArrayList<PriceHistory>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final PriceHistory _item;
            final int _tmpHistoryId;
            _tmpHistoryId = _cursor.getInt(_cursorIndexOfHistoryId);
            final String _tmpCommodityId;
            if (_cursor.isNull(_cursorIndexOfCommodityId)) {
              _tmpCommodityId = null;
            } else {
              _tmpCommodityId = _cursor.getString(_cursorIndexOfCommodityId);
            }
            final double _tmpPrice;
            _tmpPrice = _cursor.getDouble(_cursorIndexOfPrice);
            final long _tmpDate;
            _tmpDate = _cursor.getLong(_cursorIndexOfDate);
            _item = new PriceHistory(_tmpHistoryId,_tmpCommodityId,_tmpPrice,_tmpDate);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
