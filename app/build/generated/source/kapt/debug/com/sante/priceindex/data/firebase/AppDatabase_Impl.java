package com.sante.priceindex.data.firebase;

import androidx.annotation.NonNull;
import androidx.room.DatabaseConfiguration;
import androidx.room.InvalidationTracker;
import androidx.room.RoomDatabase;
import androidx.room.RoomOpenHelper;
import androidx.room.migration.AutoMigrationSpec;
import androidx.room.migration.Migration;
import androidx.room.util.DBUtil;
import androidx.room.util.TableInfo;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import java.lang.Class;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.annotation.processing.Generated;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class AppDatabase_Impl extends AppDatabase {
  private volatile CommodityDao _commodityDao;

  @Override
  @NonNull
  protected SupportSQLiteOpenHelper createOpenHelper(@NonNull final DatabaseConfiguration config) {
    final SupportSQLiteOpenHelper.Callback _openCallback = new RoomOpenHelper(config, new RoomOpenHelper.Delegate(1) {
      @Override
      public void createAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("CREATE TABLE IF NOT EXISTS `commodities` (`id` TEXT NOT NULL, `name` TEXT NOT NULL, `mandiPricePerKg` REAL NOT NULL, `unit` TEXT NOT NULL, `trend` TEXT NOT NULL, `previousPrice` REAL NOT NULL, `isFavourite` INTEGER NOT NULL, `lastUpdated` INTEGER NOT NULL, PRIMARY KEY(`id`))");
        db.execSQL("CREATE TABLE IF NOT EXISTS `price_history` (`historyId` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `commodityId` TEXT NOT NULL, `price` REAL NOT NULL, `date` INTEGER NOT NULL)");
        db.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        db.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '8e04fd44fea64966e55bad287310b65c')");
      }

      @Override
      public void dropAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("DROP TABLE IF EXISTS `commodities`");
        db.execSQL("DROP TABLE IF EXISTS `price_history`");
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onDestructiveMigration(db);
          }
        }
      }

      @Override
      public void onCreate(@NonNull final SupportSQLiteDatabase db) {
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onCreate(db);
          }
        }
      }

      @Override
      public void onOpen(@NonNull final SupportSQLiteDatabase db) {
        mDatabase = db;
        internalInitInvalidationTracker(db);
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onOpen(db);
          }
        }
      }

      @Override
      public void onPreMigrate(@NonNull final SupportSQLiteDatabase db) {
        DBUtil.dropFtsSyncTriggers(db);
      }

      @Override
      public void onPostMigrate(@NonNull final SupportSQLiteDatabase db) {
      }

      @Override
      @NonNull
      public RoomOpenHelper.ValidationResult onValidateSchema(
          @NonNull final SupportSQLiteDatabase db) {
        final HashMap<String, TableInfo.Column> _columnsCommodities = new HashMap<String, TableInfo.Column>(8);
        _columnsCommodities.put("id", new TableInfo.Column("id", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCommodities.put("name", new TableInfo.Column("name", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCommodities.put("mandiPricePerKg", new TableInfo.Column("mandiPricePerKg", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCommodities.put("unit", new TableInfo.Column("unit", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCommodities.put("trend", new TableInfo.Column("trend", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCommodities.put("previousPrice", new TableInfo.Column("previousPrice", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCommodities.put("isFavourite", new TableInfo.Column("isFavourite", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCommodities.put("lastUpdated", new TableInfo.Column("lastUpdated", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysCommodities = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesCommodities = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoCommodities = new TableInfo("commodities", _columnsCommodities, _foreignKeysCommodities, _indicesCommodities);
        final TableInfo _existingCommodities = TableInfo.read(db, "commodities");
        if (!_infoCommodities.equals(_existingCommodities)) {
          return new RoomOpenHelper.ValidationResult(false, "commodities(com.sante.priceindex.data.model.Commodity).\n"
                  + " Expected:\n" + _infoCommodities + "\n"
                  + " Found:\n" + _existingCommodities);
        }
        final HashMap<String, TableInfo.Column> _columnsPriceHistory = new HashMap<String, TableInfo.Column>(4);
        _columnsPriceHistory.put("historyId", new TableInfo.Column("historyId", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPriceHistory.put("commodityId", new TableInfo.Column("commodityId", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPriceHistory.put("price", new TableInfo.Column("price", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPriceHistory.put("date", new TableInfo.Column("date", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysPriceHistory = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesPriceHistory = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoPriceHistory = new TableInfo("price_history", _columnsPriceHistory, _foreignKeysPriceHistory, _indicesPriceHistory);
        final TableInfo _existingPriceHistory = TableInfo.read(db, "price_history");
        if (!_infoPriceHistory.equals(_existingPriceHistory)) {
          return new RoomOpenHelper.ValidationResult(false, "price_history(com.sante.priceindex.data.model.PriceHistory).\n"
                  + " Expected:\n" + _infoPriceHistory + "\n"
                  + " Found:\n" + _existingPriceHistory);
        }
        return new RoomOpenHelper.ValidationResult(true, null);
      }
    }, "8e04fd44fea64966e55bad287310b65c", "a8d217a5334a88f4c44f56d383da4c05");
    final SupportSQLiteOpenHelper.Configuration _sqliteConfig = SupportSQLiteOpenHelper.Configuration.builder(config.context).name(config.name).callback(_openCallback).build();
    final SupportSQLiteOpenHelper _helper = config.sqliteOpenHelperFactory.create(_sqliteConfig);
    return _helper;
  }

  @Override
  @NonNull
  protected InvalidationTracker createInvalidationTracker() {
    final HashMap<String, String> _shadowTablesMap = new HashMap<String, String>(0);
    final HashMap<String, Set<String>> _viewTables = new HashMap<String, Set<String>>(0);
    return new InvalidationTracker(this, _shadowTablesMap, _viewTables, "commodities","price_history");
  }

  @Override
  public void clearAllTables() {
    super.assertNotMainThread();
    final SupportSQLiteDatabase _db = super.getOpenHelper().getWritableDatabase();
    try {
      super.beginTransaction();
      _db.execSQL("DELETE FROM `commodities`");
      _db.execSQL("DELETE FROM `price_history`");
      super.setTransactionSuccessful();
    } finally {
      super.endTransaction();
      _db.query("PRAGMA wal_checkpoint(FULL)").close();
      if (!_db.inTransaction()) {
        _db.execSQL("VACUUM");
      }
    }
  }

  @Override
  @NonNull
  protected Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
    final HashMap<Class<?>, List<Class<?>>> _typeConvertersMap = new HashMap<Class<?>, List<Class<?>>>();
    _typeConvertersMap.put(CommodityDao.class, CommodityDao_Impl.getRequiredConverters());
    return _typeConvertersMap;
  }

  @Override
  @NonNull
  public Set<Class<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecs() {
    final HashSet<Class<? extends AutoMigrationSpec>> _autoMigrationSpecsSet = new HashSet<Class<? extends AutoMigrationSpec>>();
    return _autoMigrationSpecsSet;
  }

  @Override
  @NonNull
  public List<Migration> getAutoMigrations(
      @NonNull final Map<Class<? extends AutoMigrationSpec>, AutoMigrationSpec> autoMigrationSpecs) {
    final List<Migration> _autoMigrations = new ArrayList<Migration>();
    return _autoMigrations;
  }

  @Override
  public CommodityDao commodityDao() {
    if (_commodityDao != null) {
      return _commodityDao;
    } else {
      synchronized(this) {
        if(_commodityDao == null) {
          _commodityDao = new CommodityDao_Impl(this);
        }
        return _commodityDao;
      }
    }
  }
}
