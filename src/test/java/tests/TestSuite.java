package tests;


import org.junit.platform.suite.api.SelectClasses;
import org.junit.platform.suite.api.Suite;
import tests.auth.AuthNegative;
import tests.auth.AuthPositive;
import tests.create_user.CreateUserTestsNegative;
import tests.create_user.CreateUserTestsPositive;
import tests.delete_user.DeleteUserNegative;
import tests.delete_user.DeleteUserPositive;
import tests.read_user.ReadUsersTestsNegative;
import tests.read_user.ReadUsersTestsPositive;
import tests.update_user.UpdateUserNegative;
import tests.update_user.UpdateUserPositive;

@Suite
@SelectClasses({
    AuthPositive.class,
    AuthNegative.class,
    CreateUserTestsPositive.class,
    CreateUserTestsNegative.class,
    ReadUsersTestsPositive.class,
    ReadUsersTestsNegative.class,
    UpdateUserPositive.class,
    UpdateUserNegative.class,
    DeleteUserPositive.class,
    DeleteUserNegative.class
})
public class TestSuite {
}
