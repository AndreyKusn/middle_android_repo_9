import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test
import ru.yandex.loginapp.LoginScreenState
import ru.yandex.loginapp.LoginViewModel

@OptIn(ExperimentalCoroutinesApi::class)
class LoginViewModelTest {

    private lateinit var viewModel: LoginViewModel
    private val testDispatcher = StandardTestDispatcher()

    @Before
    fun setUp() {
        Dispatchers.setMain(testDispatcher)
        viewModel = LoginViewModel()
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `login with empty fields sets EmptyFieldsError`() = runTest {
        val testEmail = ""
        val testPassword = ""
        val expected = LoginScreenState.EmptyFieldsError

        viewModel.login(testEmail, testPassword)

        val actual = viewModel.state.value
        assertEquals(expected, actual)
    }

    @Test
    fun `login with invalid email sets EmailValidationError`() = runTest {
        val testEmail = "abc"
        val testPassword = "abc"
        val expected = LoginScreenState.EmailValidationError

        viewModel.login(testEmail, testPassword)

        val actual = viewModel.state.value
        assertEquals(expected, actual)
    }

    @Test
    fun `login with valid data sets Loading`() = runTest {
        val testEmail = "abc@abc.com"
        val testPassword = "abc"
        val expected = LoginScreenState.Loading

        viewModel.login(testEmail, testPassword)
        testDispatcher.scheduler.runCurrent()

        val actual = viewModel.state.value
        assertEquals(expected, actual)
    }

    @Test
    fun `login with valid data sets Loading then Success`() = runTest {
        val testEmail = "abc@abc.com"
        val testPassword = "abc"
        val expected = LoginScreenState.Success

        viewModel.login(testEmail, testPassword)
        testDispatcher.scheduler.runCurrent()
        testDispatcher.scheduler.advanceTimeBy(4000)

        val actual = viewModel.state.value
        assertEquals(expected, actual)
    }
}